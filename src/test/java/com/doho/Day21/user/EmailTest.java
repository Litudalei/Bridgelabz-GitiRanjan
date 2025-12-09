package com.doho.Day21.user;



import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class EmailTest {

    private String email;
    private boolean expected;

    UserValidator validator = new UserValidator();

    public EmailTest(String email, boolean expected) {
        this.email = email;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Collection input() {
        return Arrays.asList(new Object[][] {
                {"abc@yahoo.com", true},
                {"abc-100@yahoo.com", true},
                {"abc.100@yahoo.com", true},
                {"abc111@abc.com", true},
                {"abc@1.com", true},
                {"abc@gmail.com.com", true},
                {"abc+100@gmail.com", true},

                {"abc", false},
                {"abc@.com.my", false},
                {"abc123@gmail.a", false},
                {"abc123@.com", false},
                {"abc123@.com.com", false},
                {".abc@abc.com", false}
        });
    }

    @Test
    public void givenEmail_ShouldValidateAsExpected() {
        try {
            boolean result = validator.validateEmail(email);
            assertEquals(expected, result);
        } catch (InvalidUserDetailException e) {
            assertFalse(expected);
        }
    }
}

