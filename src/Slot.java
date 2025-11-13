public class Slot {
    private long id;
    private long startAt;
    private long endAt;
    private int basePriceCents;
    private SlotStatus status;
    private long userId;

    public Slot(long id, long startAt, long endAt, int basePriceCents, SlotStatus status, long userId) {
        this.id = id;
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCents = basePriceCents;
        this.status = status;
        this.userId = userId;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d, Start: %d, End: %d, Price: %d коп., Status: %s, UserID: %d",
                id, startAt, endAt, basePriceCents, status, userId
        );
    }

    public long getId() { return id; }
    public long getStartAt() { return startAt; }
    public long getEndAt() { return endAt; }
    public int getBasePriceCents() { return basePriceCents; }
    public SlotStatus getStatus() { return status; }
    public long getUserId() { return userId; }
}
