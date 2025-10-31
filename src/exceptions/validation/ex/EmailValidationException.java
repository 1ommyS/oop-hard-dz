package exceptions.validation.ex;

public class EmailValidationException extends ValidationException {
    public EmailValidationException() {
        super("Поле email заполненно неверно.");
    }
}