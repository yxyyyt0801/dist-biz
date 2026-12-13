package com.sciatta.dist.biz.api.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.HibernateValidator;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class UserValidationTest {

    private static final ValidatorFactory FACTORY = Validation.byProvider(HibernateValidator.class)
            .configure()
            .messageInterpolator(new ParameterMessageInterpolator())
            .buildValidatorFactory();

    private static final Validator VALIDATOR = FACTORY.getValidator();

    @AfterAll
    static void closeFactory() {
        FACTORY.close();
    }

    @Test
    void shouldPassWhenFieldsAreValid() {
        User user = new User();
        user.setId(1L);
        user.setName("rain");

        assertThat(VALIDATOR.validate(user)).isEmpty();
    }

    @Test
    void shouldFailWhenIdIsNull() {
        User user = new User();
        user.setName("rain");

        Set<ConstraintViolation<User>> violations = VALIDATOR.validate(user);

        assertThat(violations).hasSize(1);
        ConstraintViolation<User> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("id");
        assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType())
                .isEqualTo(NotNull.class);
    }

    @Test
    void shouldFailWhenNameIsNull() {
        User user = new User();
        user.setId(1L);

        Set<ConstraintViolation<User>> violations = VALIDATOR.validate(user);

        assertThat(violations).hasSize(2);
        assertThat(violations)
                .extracting(violation -> violation.getPropertyPath().toString())
                .containsOnly("name");
        assertThat(violations)
                .extracting(violation -> violation.getConstraintDescriptor()
                        .getAnnotation().annotationType().getSimpleName())
                .containsExactlyInAnyOrder("NotNull", "NotBlank");
    }

    @Test
    void shouldFailWhenNameIsEmpty() {
        User user = new User();
        user.setId(1L);
        user.setName("");

        Set<ConstraintViolation<User>> violations = VALIDATOR.validate(user);

        assertThat(violations).hasSize(1);
        ConstraintViolation<User> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("name");
        assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType())
                .isEqualTo(NotBlank.class);
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        User user = new User();
        user.setId(1L);
        user.setName(" ");

        Set<ConstraintViolation<User>> violations = VALIDATOR.validate(user);

        assertThat(violations).hasSize(1);
        ConstraintViolation<User> violation = violations.iterator().next();
        assertThat(violation.getPropertyPath().toString()).isEqualTo("name");
        assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType())
                .isEqualTo(NotBlank.class);
    }
}
