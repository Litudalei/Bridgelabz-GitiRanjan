package com.doho.Day21.user;


import org.junit.Test;
import static org.junit.Assert.*;

public class UserValidatorTest {

    UserValidator validator = new UserValidator();

    // FIRST NAME
    @Test
    public void givenValidFirstName_ShouldReturnTrue() throws Exception {
        assertTrue(validator.validateFirstName("John"));
    }

    @Test
    public void givenInvalidFirstName_ShouldThrowException() {
        try {
            validator.validateFirstName("jo");
            fail("Expected Exception");
        } catch (InvalidUserDetailException e) {
            assertEquals(InvalidUserDetailException.ExceptionType.INVALID_FIRST_NAME, e.type);
        }
    }

    // EMAIL
    @Test
    public void givenValidEmail_ShouldReturnTrue() throws Exception {
        assertTrue(validator.validateEmail("abc.xyz@domain.com"));
    }

    @Test
    public void givenInvalidEmail_ShouldThrowException() {
        try {
            validator.validateEmail("abc()*@gmail.com");
            fail("Expected Exception");
        } catch (InvalidUserDetailException e) {
            assertEquals(InvalidUserDetailException.ExceptionType.INVALID_EMAIL, e.type);
        }
    }
}

