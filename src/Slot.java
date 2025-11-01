public class Slot implements Identifiable, Validatable, SlotPricing {

    public enum SlotStatus {
        AVAILABLE("Доступно"),
        BOOKED("Забранированно");

        private String name;

        SlotStatus(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    private long iD;
    private long startAt;
    private long endAt;
    private int basePriceCents;
    private SlotStatus status;


    public Slot(long startAt, long endAt, int basePriceCents, SlotStatus status) {
        this.iD = IdGeneration.genId();
        this.startAt = startAt;
        this.endAt = endAt;
        this.basePriceCents = basePriceCents;
        this.status = status;
        validate();
    }

    public static Slot returnBySlot(long id, Slot[] x) {
        for (Slot slot : x) {
            if (id == slot.getId())
                return slot;
        }
        throw new IllegalArgumentException("Слот с таким ID нет " + id);
    }


    @Override
    public long getId() {
        return iD;
    }

    public void setiD(long iD) {
        if (iD < 0) throw new SlotException("ID должен быть больше 0");
        this.iD = iD;
    }

    public long getStartAt() {
        return startAt;
    }

    public void setStartAt(long startAt) {
        if (startAt < 0) throw new SlotException("Время не должно быть меньше 0");
        this.startAt = startAt;
    }

    public long getEndAt() {
        return endAt;
    }

    public void setEndAt(long endAt) {
        if (endAt < 0) throw new SlotException("Время не должно быть меньше 0");
        this.endAt = endAt;
    }

    public int getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(int basePriceCents) {
        if (basePriceCents < 0) throw new SlotException("Стоимость не должно быть меньше 0");
        this.basePriceCents = basePriceCents;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public void setStatus(SlotStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "\n\" +Slot{" + "Стоимость=" + basePriceCents +
                ", iD=" + iD + ", Начало=" + startAt +
                ", Конец=" + endAt + ", status=" + status + "\n";
    }

    @Override
    public boolean validate() {
        if (startAt < 0 || endAt < 0) throw new SlotException("Время не может быть меньше 0");
        if (startAt > endAt) throw new SlotException("Время начала должно быть раньше времени окончания");
        if (basePriceCents < 0) throw new SlotException("Цена не должна быть меньше 0");
        return true;
    }

    @Override
    public long calculatePrice(User user, Slot slot) {
        long duration = slot.getEndAt() - slot.getStartAt();
        long durationHours = duration / (60 * 60 * 1000L);

        if (user.getPromoCode() == 0) {
            long price = durationHours * slot.getBasePriceCents();
            return price;
        } else {
            long priceWithPromo = durationHours * (slot.getBasePriceCents() - user.getPromoCode());
            return priceWithPromo;
        }
    }
}


