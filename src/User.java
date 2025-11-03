public class User implements Identifiable, Validatable {
    final private long id;
    private String email;
    private String fullName;
    final private long createdAt;
    final private String promoCode;

    public User(long createdAt, String promoCode, String email, String fullName) {
        this.id = BookingFieldsValidator.nextId();
        this.createdAt = createdAt;
        this.promoCode = promoCode;
        this.email = email;
        this.fullName = fullName;
        isGoodInput();
    }

    public void isGoodInput() {
        BookingFieldsValidator.isUserValid(email, fullName, createdAt, System.currentTimeMillis());
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", createdAt=" + createdAt +
                ", promoCode='" + promoCode + '\'' +
                '}';
    }
}
