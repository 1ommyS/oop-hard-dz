public interface Interactive {
    void bookSlot(long userId, long slotId); //оформить бронирование (BOOKED) и создать Order.

    void cancelOrder(long orderId);
}
