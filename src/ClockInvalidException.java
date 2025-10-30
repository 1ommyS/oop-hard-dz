public class ClockInvalidException extends RuntimeException {
    public ClockInvalidException(String message) {
        super(message);
    }

  @Override
  public String toString() {
    return "ClockInvalidException{" +
            "message = " + getMessage() + "\n" +
            "}";
  }
}
