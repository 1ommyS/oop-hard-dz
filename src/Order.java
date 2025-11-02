public class Order implements Identifiable, Validatable {

    private long id;
    private long userId;
    private long createdAt;
    private long priceCents;
    private Status status;

    enum Status {
        CREATED,
        PAID,
        CANCELLED;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order " +
                "id = " + id +
                "/ userId = " + userId +
                "/ createdAt = " + createdAt +
                "/ priceCents = " + priceCents +
                "/ status = " + status;
    }

    public Order(long userId, long createdAt, long priceCents) {
        id = CreateID.nextId();
        this.userId = userId;
        this.createdAt = createdAt;
        this.priceCents = priceCents;
        this.status = Status.CREATED;
    }

    @Override
    public long getId() {
        return 0;
    }

    @Override
    public boolean validate() {
        return false;
    }
}
