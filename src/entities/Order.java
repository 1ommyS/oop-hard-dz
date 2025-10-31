package entities;

import contracts.Identifiable;
import contracts.Validatable;
import helpers.IdGenerator;
import validation.EntityValidator;

public class Order implements Identifiable, Validatable {
    private long userId;
    private long slotId;
    private int priceCents;
    private long id = IdGenerator.nextId();
    private long createdAt = System.currentTimeMillis();
    private Status status = Status.CREATED;

    public enum Status {
        CREATED,
        PAID,
        CANCELLED
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setSlotId(long slotId) {
        this.slotId = slotId;
    }

    public void setPriceCents(int priceCents) {
        this.priceCents = priceCents;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public boolean isValid() {
        return EntityValidator.isOrderValid(createdAt, priceCents);
    }

    @Override
    public long getId() {
        return id;
    }
}