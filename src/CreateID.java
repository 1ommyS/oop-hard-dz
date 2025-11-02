public class CreateID {

    private static long id = 1;

    static long nextId() {
        return id++;
    }
}
