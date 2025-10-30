public class TimeDeliveryException extends RuntimeException {
    public TimeDeliveryException(String message) {
        super(message);
    }

  @Override
  public String toString() {
    return "TimeDeliveryException{" +
            "message = " + getMessage() + "\n" +
            "}";
  }
}
