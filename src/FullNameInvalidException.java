public class FullNameInvalidException extends RuntimeException {
    public FullNameInvalidException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "FullNameInvalidException{" +
                "message = " + getMessage() + "\n" +
                "}";
    }
}
