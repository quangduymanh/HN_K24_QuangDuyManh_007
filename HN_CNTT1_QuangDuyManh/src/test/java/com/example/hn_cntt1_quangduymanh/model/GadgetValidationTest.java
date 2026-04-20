package com.example.hn_cntt1_quangduymanh.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GadgetValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void brandWithWhitespace_shouldFailValidation() {
        Artword gadget = new Artword();
        gadget.setProductName("MacBook M3");
        gadget.setBrand("Apple Inc");
        gadget.setStockQuantity(1);

        Set<ConstraintViolation<Artword>> violations = validator.validate(gadget);

        assertTrue(violations.stream().anyMatch(v -> "brand".equals(v.getPropertyPath().toString())));
    }

    @Test
    void negativeStock_shouldFailValidation() {
        Artword gadget = new Artword();
        gadget.setProductName("ThinkPad X1");
        gadget.setBrand("Lenovo");
        gadget.setStockQuantity(-1);

        Set<ConstraintViolation<Artword>> violations = validator.validate(gadget);

        assertTrue(violations.stream().anyMatch(v -> "stockQuantity".equals(v.getPropertyPath().toString())));
    }
}

