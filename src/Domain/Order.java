package Domain;

import Contracts.Identifiable;
import Contracts.Validatable;
import Others.GeneratorId;
import Validators.OrderValidator;

public class Order implements Validatable, Identifiable {
    public enum Status {
        CREATED,
        PAID,
        CANCELLED
        ;
    }
    private int id;
    private int userId;
    private int slotId;
    private int createdAt;
    private int priceCents;
    private Status status = Status.CREATED;

    public Order(int userId, int slotId, int createdAt, int priceCents, Status status) {
        this.id = GeneratorId.nextId();
        this.userId = userId;
        this.slotId = slotId;
        this.createdAt = createdAt;
        this.priceCents = priceCents;
        this.status = status;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public boolean isValid() {
        OrderValidator.validateOrder(userId, slotId, createdAt, priceCents);
        return true;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getPriceCents() {
        return priceCents;
    }

    public void setPriceCents(int priceCents) {
        this.priceCents = priceCents;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Order returnById(int id, Order[] orders) {
        if (id > orders.length || id < 0) throw new IllegalArgumentException("wrong order id");
        return orders[id];
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", slotId='" + slotId + '\'' +
                ", createdAt=" + createdAt +
                ", priceCents=" + priceCents +
                ", status=" + status +
                '}';
    }
}
