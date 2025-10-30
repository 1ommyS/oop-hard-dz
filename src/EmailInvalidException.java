public class EmailInvalidException extends RuntimeException {
    public EmailInvalidException(String message) {
        super(message);
    }

  @Override
  public String toString() {
    return "EmailInvalidException{" +
            "message = " + getMessage() + "\n" +
            "}";
  }
}
