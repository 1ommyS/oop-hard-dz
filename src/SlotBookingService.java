public interface SlotBookingService {
    Order[] bookSlot(long userId, long slotId);

    Order[] cancelOrder(long orderId);



}
