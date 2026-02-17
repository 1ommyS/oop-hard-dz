package Validators;

import Exceptions.WrongUserParamException;

public class UserValidator {
    private final static int N = 4;

    public static void validateEmail(String email) {
        if (email == null || email.isEmpty() || !email.contains("@")) throw new WrongUserParamException("Invalid email");
    }

    public static void validateFullName(String fullName) {
        if (fullName == null || fullName.isEmpty() || fullName.length() < N)
            throw new WrongUserParamException("Invalid full name");
    }

    public static void validateUserParams (String email, String fullName) {
        validateEmail(email);
        validateFullName(fullName);
    }
}
