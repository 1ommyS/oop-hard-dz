package exceptions.service.ex;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String className, long id) {
        super(String.format("Объект %s с номером %d не найден", className, id));
    }
}