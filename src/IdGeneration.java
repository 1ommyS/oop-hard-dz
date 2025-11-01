public class IdGeneration {
    private static long id = 1;

    public static long genId() {
        return id++;
    }
}
