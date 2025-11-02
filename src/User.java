
import java.util.Date;

public class User implements Identifiable, Validatable {

    private long id;
    private String email;
    private String fullName;
    private long createdAt;
    private String promoCode;

    @Override
    public String toString() {
        return "User " +
                "id = " + id +
                "/ email = " + email +
                "/ fullName = " + fullName +
                "/ createdAt = " + createdAt +
                "/ promoCode = " + promoCode;
    }

    public String getPromoCode() {
        return promoCode;
    }

    @Override
    public long getId() {
        return id;
    }

    @Override
    public boolean validate() {

        StringBuilder err = new StringBuilder("Ошибки: ");
        Date date = new Date();

        if (!UtilsValidation.notBlank(email) || !email.contains("@")) err.append("email");
        if (!UtilsValidation.notBlank(fullName) || fullName.length() < 6) err.append(", fullName");
        if (createdAt > date.getTime()) err.append(", Data");

        if (err.length() > 8) throw new UserException(err.toString());
        return true;
    }

    public User(String email, String fullName, long createdAt, String promoCode) {
        id = CreateID.nextId();
        this.email = email;
        this.fullName = fullName;
        this.createdAt = createdAt;
        this.promoCode = promoCode;
        validate();
    }
}
