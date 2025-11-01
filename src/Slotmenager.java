import java.util.Arrays;

public class Slotmenager {
   private Slot[] slots;

    public Slotmenager(Slot[] slots) {
        this.slots = slots;
    }

    //метд сделал сам!! в гпт посмотрел что такое перекрытие и метод нижний подсмотрел
    public void addSlot(Slot slot) {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] != null) {
                if (slots[i].getStartAt() == slot.getStartAt() &&
                        slots[i].getEndAt() == slot.getEndAt()) {
                    throw new SlotException("Слот с таким временем уже существует");
                }
                if (hasOverlap(slots[i], slot)) {
                    throw new SlotException("Слоты перекрываются по времени");
                }
            }
        }
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == null) {
                slots[i] = slot;
                return;
            }
        }
        throw new SlotException("Нет места для нового слота");
    }

    private boolean hasOverlap(Slot slot1, Slot slot2) {
        return slot1.getStartAt() < slot2.getEndAt() &&
                slot2.getStartAt() < slot1.getEndAt();
    }

    @Override
    public String toString() {
        return "Список свободных слотов{" +
                "Слот=" + Arrays.toString(slots) +
                '}';
    }
}

