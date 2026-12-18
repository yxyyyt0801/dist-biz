package com.sciatta.dist.biz.web.mvc.exception;

import com.sciatta.dist.biz.api.ApiResponse;
import com.sciatta.dist.biz.api.enums.StatusCode;
import com.sciatta.dist.biz.api.model.User;
import com.sciatta.dist.biz.web.client.rest.ClientConstraintViolationException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldHandleMethodArgumentNotValid() throws Exception {
        MethodParameter parameter = new MethodParameter(
                TestController.class.getDeclaredMethod("handle", User.class), 0);
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new User(), "user");
        bindingResult.addError(new FieldError("user", "name", "name 不能为空"));

        ApiResponse<Map<String, String>> response = handler.handleMethodArgumentNotValid(
                new MethodArgumentNotValidException(parameter, bindingResult));

        assertThat(response.getCode()).isEqualTo(StatusCode.SERVER_VIOLATION_EXCEPTION.getCode());
        assertThat(response.getMessage()).isEqualTo("参数校验失败");
        assertThat(response.getBody()).containsEntry("name", "name 不能为空");
    }

    @Test
    void shouldHandleConstraintViolation() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            User user = new User();
            user.setId(1L);
            user.setName("");
            Set<ConstraintViolation<User>> violations = validator.validate(user);

            ApiResponse<Map<String, String>> response =
                    handler.handleConstraintViolation(new ConstraintViolationException(violations));

            assertThat(response.getCode()).isEqualTo(StatusCode.SERVER_VIOLATION_EXCEPTION.getCode());
            assertThat(response.getBody()).containsKey("name");
        }
    }

    @Test
    void shouldHandleClientConstraintViolation() {
        ClientConstraintViolationException exception =
                new ClientConstraintViolationException("name: 不能为空");

        ApiResponse<String> response = handler.handleClientConstraintViolation(exception);

        assertThat(response.getCode()).isEqualTo(StatusCode.CLIENT_VIOLATION_EXCEPTION.getCode());
        assertThat(response.getMessage()).isEqualTo("参数校验失败");
        assertThat(response.getBody()).isEqualTo("name: 不能为空");
    }

    @Test
    void shouldHandleHttpMessageNotReadable() {
        HttpMessageNotReadableException exception =
                new HttpMessageNotReadableException("test", (HttpInputMessage) null);

        ApiResponse<Map<String, String>> response = handler.handleHttpMessageNotReadable(exception);

        assertThat(response.getCode()).isEqualTo(StatusCode.SERVER_VIOLATION_EXCEPTION.getCode());
        assertThat(response.getMessage()).isEqualTo("请求体格式错误");
        assertThat(response.getBody()).containsEntry("body", "请求体无法解析，请检查 JSON 格式及字段类型");
    }

    static class TestController {
        void handle(User user) {
        }
    }
}
