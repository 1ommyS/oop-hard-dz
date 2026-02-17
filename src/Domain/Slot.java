package Domain;

import Contracts.Identifiable;
import Contracts.Validatable;
import Others.GeneratorId;
import Validators.SlotValidator;

public class Slot implements Identifiable, Validatable {
    private static final Double DISCOUNT = 0.85;
    private int id;
    private int startAt;
    private int endAt;
    private int basePriceCents;

    public enum Status {
        AVAILABLE,
        BOOKED
        ;
    }

    private Status status = Status.AVAILABLE;

    public Slot(int startAt, int endAt, int basePriceCents, Status status) {
        this.id = GeneratorId.nextId();
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCents = basePriceCents;
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStartAt() {
        return startAt;
    }

    public void setStartAt(int startAt) {
        this.startAt = startAt;
    }

    public int getEndAt() {
        return endAt;
    }

    public void setEndAt(int endAt) {
        this.endAt = endAt;
    }

    public int getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(int basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public boolean isValid() {
        SlotValidator.ValidateSlotParams(startAt, endAt, basePriceCents);
        return true;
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
