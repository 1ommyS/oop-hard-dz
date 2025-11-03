public class OutOfQueueLimitException extends RuntimeException {
    public OutOfQueueLimitException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "OutOfQueueLimitException{" + getMessage() + "}";
    }
}