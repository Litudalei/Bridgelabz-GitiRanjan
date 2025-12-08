package com.test.Day20.user;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorTest {

    UserValidator validator = new UserValidator();

    @Test
    void givenValidFirstName_shouldReturnTrue() throws Exception {
        assertTrue(validator.validateFirstName("John"));
    }

    @Test
    void givenInvalidFirstName_shouldThrowException() {
        assertThrows(UserValidationException.class,
                () -> validator.validateFirstName("jo"));
    }

    @Test
    void givenValidEmail_shouldReturnTrue() throws Exception {
        assertTrue(validator.validateEmail("abc.xyz@bl.co.in"));
    }

    @Test
    void givenInvalidEmail_shouldThrowException() {
        assertThrows(UserValidationException.class,
                () -> validator.validateEmail("abc@abc@gmail.com"));
    }

    @Test
    void givenValidMobile_shouldReturnTrue() throws Exception {
        assertTrue(validator.validateMobile("91 9876543210"));
    }

    @Test
    void givenInvalidMobile_shouldThrowException() {
        assertThrows(UserValidationException.class,
                () -> validator.validateMobile("9876543210"));
    }

    @Test
    void givenValidPassword_shouldReturnTrue() throws Exception {
        assertTrue(validator.validatePassword("Abc@1234"));
    }

    @Test
    void givenInvalidPassword_shouldThrowException() {
        assertThrows(UserValidationException.class,
                () -> validator.validatePassword("abc123"));
    }
}
