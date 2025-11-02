

public class Slot implements Identifiable, Validatable {

    private long id;
    private long startAt;
    private long endAt;
    private int basePriceCent;
    private Status status;

    enum Status {
        ENUM_AVAILABLE,
        BOOKED;
    }

    @Override
    public String toString() {
        return "Slot " +
                "id = " + id +
                "/ startAt = " + startAt +
                "/ endAt = " + endAt +
                "/ basePriceCent = " + basePriceCent +
                "/ status = " + status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public long getStartAt() {
        return startAt;
    }

    public long getEndAt() {
        return endAt;
    }

    public int getBasePriceCent() {
        return basePriceCent;
    }

    @Override
    public long getId() {
        return id;
    }

    @Override
    public boolean validate() {
        StringBuilder err = new StringBuilder("Ошибки: ");
        if (UtilsValidation.requireBefore(startAt, endAt)) err.append("Ошибка в дате");
        if (basePriceCent < 0) err.append("Ошибка в цене");
        if (err.length() > 8) throw new SlotException(err.toString());
        return true;
    }

    public Slot(long startAt, long endAt, int basePriceCent) {
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCent = basePriceCent;
        this.status = Status.ENUM_AVAILABLE;
        validate();
        id = CreateID.nextId();
    }
}
