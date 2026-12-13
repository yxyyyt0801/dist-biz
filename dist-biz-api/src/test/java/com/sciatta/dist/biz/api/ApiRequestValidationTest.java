package com.sciatta.dist.biz.api;

import com.sciatta.dist.biz.api.model.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.HibernateValidator;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings("deprecation")
class ApiRequestValidationTest {

    private static final ValidatorFactory FACTORY = Validation.byProvider(HibernateValidator.class)
            .configure()
            .messageInterpolator(new ParameterMessageInterpolator())
            .buildValidatorFactory();

    private static final Validator VALIDATOR = FACTORY.getValidator();

    @AfterAll
    static void closeFactory() {
        FACTORY.close();
    }

    private ApiRequest<User> requestWith(User user) {
        ApiRequest<User> request = new ApiRequest<>();
        request.setBody(user);
        return request;
    }

    @Test
    void shouldPassWhenBodyIsNull() {
        assertThat(VALIDATOR.validate(new ApiRequest<User>())).isEmpty();
    }

    @Test
    void shouldPassWhenBodyIsValid() {
        User user = new User();
        user.setId(1L);
        user.setName("rain");

        assertThat(VALIDATOR.validate(requestWith(user))).isEmpty();
    }

    @Test
    void shouldFailWhenBodyIdIsNull() {
        User user = new User();
        user.setName("rain");

        Set<ConstraintViolation<ApiRequest<User>>> violations = VALIDATOR.validate(requestWith(user));

        assertThat(violations).hasSize(1);
        ConstraintViolation<ApiRequest<User>> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("body.id");
    }

    @Test
    void shouldFailWhenBodyNameIsNull() {
        User user = new User();
        user.setId(1L);

        Set<ConstraintViolation<ApiRequest<User>>> violations = VALIDATOR.validate(requestWith(user));

        assertThat(violations)
                .extracting(violation -> violation.getPropertyPath().toString())
                .containsOnly("body.name");
        assertThat(violations)
                .extracting(violation -> violation.getConstraintDescriptor()
                        .getAnnotation().annotationType().getSimpleName())
                .containsExactlyInAnyOrder("NotNull", "NotBlank");
    }

    @Test
    void shouldFailWhenBodyNameIsEmpty() {
        User user = new User();
        user.setId(1L);
        user.setName("");

        Set<ConstraintViolation<ApiRequest<User>>> violations = VALIDATOR.validate(requestWith(user));

        assertThat(violations).hasSize(1);
        ConstraintViolation<ApiRequest<User>> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("body.name");
        assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType().getSimpleName())
                .isEqualTo("NotBlank");
    }

    @Test
    void shouldFailWhenBodyNameIsBlank() {
        User user = new User();
        user.setId(1L);
        user.setName(" ");

        Set<ConstraintViolation<ApiRequest<User>>> violations = VALIDATOR.validate(requestWith(user));

        assertThat(violations).hasSize(1);
        ConstraintViolation<ApiRequest<User>> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("body.name");
        assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType().getSimpleName())
                .isEqualTo("NotBlank");
    }
}
