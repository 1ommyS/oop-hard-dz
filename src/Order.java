public class Order implements Identifiable, Validatable {
    final private long id, userId, slotId, createdAt;
    private int priceCents;

    enum statusEnum {
        CREATED, PAID, CANCELLED
    }

    private Order.statusEnum status = Order.statusEnum.CREATED;

    public Order(long userId, long slotId, long createdAt, int priceCents) {
        this.id = BookingFieldsValidator.nextId();
        this.userId = userId;
        this.slotId = slotId;
        this.createdAt = createdAt;
        this.priceCents = priceCents;
        isGoodInput();
    }

    public void isGoodInput() {
        BookingFieldsValidator.isOrderValid(createdAt, System.currentTimeMillis(), priceCents);
    }

    public void cancelOrder() {
        this.status = Order.statusEnum.CANCELLED;
    }

    public boolean isPaid() {
        return status.ordinal() == 1;
    }

    public long getId() {
        return id;
    }

    public long getUserId() {
        return userId;
    }

    public long getSlotId() {
        return slotId;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public int getPriceCents() {
        return priceCents;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", userId=" + userId +
                ", slotId=" + slotId +
                ", createdAt=" + createdAt +
                ", priceCents=" + priceCents +
                ", status=" + status +
                '}';
    }
}
