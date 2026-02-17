package Others;

public class GeneratorId {
    private static int counter = 0;
    public static int nextId(){
        return counter ++;
    }
}
