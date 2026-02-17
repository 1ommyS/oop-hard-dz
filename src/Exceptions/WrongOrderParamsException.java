package Exceptions;

public class WrongOrderParamsException extends RuntimeException {
    public WrongOrderParamsException(String message) {
        super(message);
    }
}
