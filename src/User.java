import java.time.LocalDate;

public class User implements Identifiable, Validatable {
    private long id;
    private String email;
    private String fullName;
    private LocalDate createdAt;
    public String promoCode;

    public User(LocalDate createdAt, String email, String fullName, long id, String promoCode) {
        validateParams.validateEmail(email);
        validateParams.validateName(fullName);
        validateParams.validateDate(createdAt);

        this.createdAt = createdAt;
        this.email = email;
        this.fullName = fullName;
        this.id = id;
        this.promoCode = promoCode;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public void setPromoCode(String promoCode) {
        this.promoCode = promoCode;
    }

    @Override
    public long getUserId() {
        return id;
    }

    @Override
    public long getSlotId() {
        return 0;
    }

    @Override
    public long getOrderid() {
        return 0;
    }

    @Override
    public boolean validation() {
        validateParams.validateEmail(email);
        validateParams.validateName(fullName);
        validateParams.validateDate(createdAt);

        return true;
    }

    @Override
    public String toString() {
        return "User{" +
                "getId=" + id +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", createdAt=" + createdAt +
                ", promoCode='" + promoCode + '\'' +
                '}';
    }
}
