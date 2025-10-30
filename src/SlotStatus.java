public enum SlotStatus {
    AVAILABLE("Доступен"),
    BOOKED("Забронирован");

    String value;

    SlotStatus(String value) {
        this.value = value;
    }
}
