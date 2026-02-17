package Exceptions;

public class WrongUserParamException extends RuntimeException {
    public WrongUserParamException(String message) {
        super(message);
    }
}
