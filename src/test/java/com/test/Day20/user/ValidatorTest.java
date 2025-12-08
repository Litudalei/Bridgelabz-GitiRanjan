package com.test.Day20.user;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {

    UserValidator validator = new UserValidator();

    @ParameterizedTest
    @ValueSource(strings = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@abc.com.au",
            "abc+100@gmail.com",
            "abc@1.com"
    })
    void validEmails_shouldPass(String email) throws Exception {
        assertTrue(validator.validateEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "abc",
            "abc@.com.my",
            "abc@abc@gmail.com",
            ".abc@abc.com",
            "abc()*@gmail.com",
            "abc@%*.com"
    })
    void invalidEmails_shouldThrowException(String email) {
        assertThrows(UserValidationException.class,
                () -> validator.validateEmail(email));
    }
}

