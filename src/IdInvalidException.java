public class IdInvalidException extends RuntimeException {
    public IdInvalidException(String message) {
        super(message);
    }

  @Override
  public String toString() {
    return "IdInvalidException{" +
            "message= " + getMessage() + "\n" +
            "}";
  }
}
