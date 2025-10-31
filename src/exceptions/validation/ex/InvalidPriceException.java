package exceptions.validation.ex;

public class InvalidPriceException extends ValidationException {
    public InvalidPriceException() {
        super("Цена должна быть положительным числом.");
    }
}