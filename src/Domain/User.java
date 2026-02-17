package Domain;

import Contracts.Identifiable;
import Contracts.Validatable;
import Others.GeneratorId;
import Validators.UserValidator;

public class User implements Identifiable, Validatable {
    private int id;
    private String email;
    private String name;
    private int createdAt;
    private String promoCode;

    public User(String email, String name, int createdAt, String promoCode) {
        this.id = GeneratorId.nextId();
        this.email = email;
        this.name = name;
        this.createdAt = createdAt;
        this.promoCode = promoCode;
    }

    public User(String email, String name, int createdAt) {
        this.id = GeneratorId.nextId();
        this.email = email;
        this.name = name;
        this.createdAt = createdAt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public void setPromoCode(String promoCode) {
        this.promoCode = promoCode;
    }

    @Override
    public int getId() {
        return id;
    }


    @Override
    public boolean isValid() {
        UserValidator.validateUserParams(email, name);
        return true;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                ", promoCode='" + promoCode + '\'' +
                '}';
    }
}
