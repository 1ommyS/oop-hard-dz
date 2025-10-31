package exceptions.validation.ex;

public class InvalidNameException extends ValidationException {
    public InvalidNameException() {
        super("Некорректное имя пользователя.");
    }
}
