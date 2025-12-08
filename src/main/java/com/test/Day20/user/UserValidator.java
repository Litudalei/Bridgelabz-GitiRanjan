package com.test.Day20.user;



public class UserValidator {

    public boolean validateFirstName(String firstName) throws UserValidationException {
        String regex = "^[A-Z][a-zA-Z]{2,}$";

        if (firstName == null)
            throw new UserValidationException("First name cannot be null");
        if (firstName.trim().isEmpty())
            throw new UserValidationException("First name cannot be empty");

        if (!firstName.matches(regex))
            throw new UserValidationException("Invalid first name");

        return true;
    }

    public boolean validateLastName(String lastName) throws UserValidationException {
        String regex = "^[A-Z][a-zA-Z]{2,}$";

        if (lastName == null)
            throw new UserValidationException("Last name cannot be null");
        if (lastName.trim().isEmpty())
            throw new UserValidationException("Last name cannot be empty");

        if (!lastName.matches(regex))
            throw new UserValidationException("Invalid last name");

        return true;
    }

    public boolean validateEmail(String email) throws UserValidationException {

        String regex = "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9])*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,})+$";

        if (email == null)
            throw new UserValidationException("Email cannot be null");
        if (email.trim().isEmpty())
            throw new UserValidationException("Email cannot be empty");

        if (!email.matches(regex))
            throw new UserValidationException("Invalid email");

        return true;
    }

    public boolean validateMobile(String mobile) throws UserValidationException {

        String regex = "^[0-9]{2}\\s[0-9]{10}$";   // Example: 91 9876543210

        if (mobile == null)
            throw new UserValidationException("Mobile cannot be null");
        if (mobile.trim().isEmpty())
            throw new UserValidationException("Mobile cannot be empty");

        if (!mobile.matches(regex))
            throw new UserValidationException("Invalid mobile number");

        return true;
    }

    public boolean validatePassword(String password) throws UserValidationException {

        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=]).{8,}$";

        if (password == null)
            throw new UserValidationException("Password cannot be null");
        if (password.trim().isEmpty())
            throw new UserValidationException("Password cannot be empty");

        if (!password.matches(regex))
            throw new UserValidationException("Invalid password");

        return true;
    }
}

