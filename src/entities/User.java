package entities;

import contracts.Identifiable;
import contracts.Validatable;
import helpers.IdGenerator;
import validation.EntityValidator;

public class User implements Identifiable, Validatable {
    private String email;
    private String fullName;
    private long id = IdGenerator.nextId();
    private long createdAt = System.currentTimeMillis();
    private boolean hasPromoCode = false;

    public User(String email, String fullName) {
        if (EntityValidator.isUserValid(email, fullName, createdAt)) {
            this.email = email;
            this.fullName = fullName;
        }
    }

    public boolean isActivePromo() {
        return hasPromoCode;
    }

    public void activatePromo() {
        this.hasPromoCode = true;
    }

    @Override
    public boolean isValid() {
        return EntityValidator.isUserValid(email, fullName, createdAt);
    }

    @Override
    public long getId() {
        return id;
    }
}