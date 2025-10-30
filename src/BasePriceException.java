public class BasePriceException extends RuntimeException {
    public BasePriceException(String message) {
        super(message);
    }

  @Override
  public String toString() {
    return "BasePriceException{" +
            "message = " + getMessage() + "\n" +
            "}";
  }
}
