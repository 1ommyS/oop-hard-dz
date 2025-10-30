import java.time.LocalDateTime;

public class Slot implements Identifiable, Validatable, SlotPricing {
    private long id;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private float basePriceCents;
    private SlotStatus status;
    private final User[] users;

    public Slot(long id, LocalDateTime startAt, LocalDateTime endAt, float basePriceCents, SlotStatus status, User[] users) {
        this.id = id;
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCents = basePriceCents;
        this.status = status;
        this.users = users;
    }


    public float getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(float basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }

    public void setId(long id) {
        this.id = id;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public void setStatus(SlotStatus status) {
        this.status = status;
    }

    @Override
    public long getUserId() {
        return 0;
    }

    @Override
    public long getSlotId() {
        return id;
    }

    @Override
    public long getOrderid() {
        return 0;
    }

    @Override
    public boolean validation() {
        validateParams.validateDeliveryTime(startAt, endAt);
        validateParams.validatePrice(basePriceCents);

        return true;
    }

    @Override
    public float finalPrice(float basePriceCents) {
        for (int i = 0; i < users.length; i++) {
            if (users[i].getPromoCode() != null) {
                float discount = 0.9f; //10% скидка
                basePriceCents *= discount;
                return basePriceCents;
            }
        }

        return basePriceCents;
    }

    @Override
    public String toString() {
        return "Slot{" +
                "getId=" + id +
                ", startAt=" + startAt +
                ", endAt=" + endAt +
                ", basePriceCents=" + basePriceCents +
                ", status=" + status +
                '}';
    }
}
