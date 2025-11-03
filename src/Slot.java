public class Slot implements Identifiable, Validatable, SlotPricing {
    final private long id, startAt, endAt;
    private int basePriceCents;

    enum statusEnum {
        BOOKED, AVAILABLE
    }

    private statusEnum status = statusEnum.AVAILABLE;

    public Slot(long startAt, long endAt, int basePriceCents) {
        this.id = BookingFieldsValidator.nextId();
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCents = basePriceCents;
        isGoodInput();
    }

    public void isGoodInput() {
        BookingFieldsValidator.isSlotValid(startAt, endAt, basePriceCents);
    }

    public int basicPrice(int basePriceCents) {
        return basePriceCents * (int) (startAt - endAt);
    }

    public int discountPrice(int basePriceCents, int discountPercent) {
        return (basePriceCents - basePriceCents * (int) (1 - (float) (discountPercent / 100))) * (int) (startAt - endAt);
    }

    public void reserveSlot() {
        this.status = statusEnum.BOOKED;
    }

    public void freeSlot() {
        this.status = statusEnum.AVAILABLE;
    }

    public boolean isSlotAvailable() {
        return status.ordinal() == 1;
    }

    public long getId() {
        return id;
    }

    public long getStartAt() {
        return startAt;
    }

    public long getEndAt() {
        return endAt;
    }

    public int getBasePriceCents() {
        return basePriceCents;
    }

    @Override
    public String toString() {
        return "Slot{" +
                "id=" + id +
                ", startAt=" + startAt +
                ", endAt=" + endAt +
                ", basePriceCents=" + basePriceCents +
                ", status=" + status +
                '}';
    }
}
