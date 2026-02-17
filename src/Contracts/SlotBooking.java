package Contracts;

import Domain.Order;

public interface SlotBooking {
    Order bookSlot(int userId, int slotId);


    void cancelSlot(int orderId);
}
