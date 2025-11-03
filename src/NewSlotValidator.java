public class NewSlotValidator {
    public static void isValidSlot(Slot slot) {
        if (slot == null || !slot.isSlotAvailable()) {
            throw new InvalidInputException("Слот недоступен");
        }
    }
}
