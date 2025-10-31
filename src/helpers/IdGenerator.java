package helpers;

public class IdGenerator {
    private static long counterId = 0;

    public static long nextId() {
        return counterId++;
    }
}