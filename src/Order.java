import java.time.LocalDate;

public class Order implements Identifiable, Validatable, SlotPricing {
    private long id;
    private long userId;
    private long slotId;
    private LocalDate createdAt;
    private float basePriceCents;
    private OrderStatus status;
    private User[] users;
    private Slot[] slot;

    public Order(long id, long userId, long slotId, LocalDate createdAt, float basePriceCents, OrderStatus status, User[] users, Slot[] slot) {
        validateParams.validatePrice(basePriceCents);
        validateParams.validateDate(createdAt);
        validateParams.validateId(userId,slotId);

        this.id = id;
        this.userId = userId;
        this.slotId = slotId;
        this.createdAt = createdAt;
        this.basePriceCents = basePriceCents;
        this.status = status;
        this.users = users;
        this.slot = slot;
    }

    public void setId(long id) {
        this.id = id;
    }


    public void setUserId(long userId) {
        this.userId = userId;
    }


    public void setSlotId(long slotId) {
        this.slotId = slotId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public float getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(float basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public float finalPrice(float basePriceCents) {
        return basePriceCents;
    }

    @Override
    public long getUserId() {
        return userId;
    }

    @Override
    public long getSlotId() {
        return slotId;
    }

    @Override
    public long getOrderid() {
        return id;
    }

    @Override
    public boolean validation() {
        validateParams.validatePrice(basePriceCents);
        validateParams.validateDate(createdAt);

        return true;
    }

    @Override
    public String toString() {
        return "Order{" +
                "getId=" + id +
                ", userId=" + userId +
                ", slotId=" + slotId +
                ", createdAt=" + createdAt +
                ", basePriceCents=" + basePriceCents +
                ", status=" + status +
                '}';
    }
}
