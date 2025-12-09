package com.doho.Day21.user;



import java.util.regex.Pattern;

public class UserValidator {

    private static final String NAME_PATTERN = "^[A-Z][a-zA-Z]{2,}$";
    private static final String EMAIL_PATTERN = "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
    private static final String MOBILE_PATTERN = "^[0-9]{2} [0-9]{10}$";
    private static final String PASSWORD_PATTERN = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=]).{8,}$";

    public boolean validateFirstName(String name) throws InvalidUserDetailException {
        if (Pattern.matches(NAME_PATTERN, name))
            return true;

        throw new InvalidUserDetailException(
                InvalidUserDetailException.ExceptionType.INVALID_FIRST_NAME,
                "Invalid First Name");
    }

    public boolean validateLastName(String name) throws InvalidUserDetailException {
        if (Pattern.matches(NAME_PATTERN, name))
            return true;

        throw new InvalidUserDetailException(
                InvalidUserDetailException.ExceptionType.INVALID_LAST_NAME,
                "Invalid Last Name");
    }

    public boolean validateEmail(String email) throws InvalidUserDetailException {
        if (Pattern.matches(EMAIL_PATTERN, email))
            return true;

        throw new InvalidUserDetailException(
                InvalidUserDetailException.ExceptionType.INVALID_EMAIL,
                "Invalid Email");
    }

    public boolean validateMobile(String mobile) throws InvalidUserDetailException {
        if (Pattern.matches(MOBILE_PATTERN, mobile))
            return true;

        throw new InvalidUserDetailException(
                InvalidUserDetailException.ExceptionType.INVALID_MOBILE,
                "Invalid Mobile Number");
    }

    public boolean validatePassword(String password) throws InvalidUserDetailException {
        if (Pattern.matches(PASSWORD_PATTERN, password))
            return true;

        throw new InvalidUserDetailException(
                InvalidUserDetailException.ExceptionType.INVALID_PASSWORD,
                "Invalid Password");
    }
}
