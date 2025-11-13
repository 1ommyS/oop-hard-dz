public interface Validatable {
    boolean validate();
    String[] getValidationErrors();
}