package contracts;

import entities.Order;

public interface SlotBookingService {
    Order bookSlot(long userId, long slotId);
    void cancelOrder(long orderId);
    boolean isTimeAvailable(long startAt, long startEnd);
}
