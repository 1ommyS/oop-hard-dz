package exceptions.validation.ex;

public class EmptyStringException extends RuntimeException {
    public EmptyStringException() {
        super("Пустая строка.");
    }
}
