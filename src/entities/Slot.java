package entities;

import contracts.Identifiable;
import contracts.Validatable;
import helpers.IdGenerator;
import validation.EntityValidator;

public class Slot implements Identifiable, Validatable {
    private static final int DISCOUNT_FACTOR = 2;
    private long startAt;
    private long endAt;
    private int basePriceCents;
    private long id = IdGenerator.nextId();
    private Status status =  Status.AVAILABLE;

    public enum Status {
        AVAILABLE,
        BOOKED
    }

    public void setStartAt(long startAt) {
        this.startAt = startAt;
    }

    public void setEndAt(long endAt) {
        this.endAt = endAt;
    }

    public void setBasePriceCents(int basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    public int slotPricing(boolean hasPromoCode) {
      if (hasPromoCode) {
          return basePriceCents /= DISCOUNT_FACTOR;
      }
      return basePriceCents;
   }

    @Override
    public boolean isValid() {
        return EntityValidator.isSlotValid(startAt, endAt, basePriceCents);
    }

    @Override
    public long getId() {
        return id;
    }
}