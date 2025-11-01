public interface SlotBookingService {
    Order bookSlot(long userid, long slotid);

    Slot cancelOrder(long orderid);
}
