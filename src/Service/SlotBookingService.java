package Service;

import Contracts.Identifiable;
import Contracts.SlotBooking;
import Contracts.SlotPricing;
import Domain.Order;
import Domain.Slot;
import Domain.User;

import java.util.Arrays;

public class SlotBookingService implements SlotBooking, SlotPricing {
    private static final int START_LENGTH = 12;
    private static final int NOW = 4;
    User[] users = new User[START_LENGTH];
    Slot[] slots = new Slot[START_LENGTH];
    Order[] orders = new Order[START_LENGTH];

    @Override
    public Order bookSlot(int userId, int slotId) {
        User targetUser = (User) returnById(users, userId);
        Slot targetSlot = (Slot) returnById(slots, slotId);
        Order order = new Order(userId, slotId, NOW, calculateSlotPrice(targetSlot, targetUser), Order.Status.CREATED);
        targetSlot.setStatus(Slot.Status.BOOKED);
        return order;
    }

    @Override
    public void cancelSlot(int orderId) {
        Order targetOrder = (Order) returnById(orders, orderId);
        Slot targetSlot = (Slot) returnById(slots, orderId);
        targetOrder.setStatus(Order.Status.CANCELLED);
        targetSlot.setStatus(Slot.Status.AVAILABLE);
    }

    @Override
    public int calculateSlotPrice(Slot slot, User user) {
        int durationHours = slot.getEndAt() - slot.getStartAt() / (60 * 60 * 1000);
        return durationHours * slot.getStartAt() * 2 / 3;
    }


    private Identifiable returnById(Identifiable[] domains, int targetId) {
        for (Identifiable domain : domains) {
            if (domain.getId() == targetId) {
                return domain;
            }
        }
        throw new IllegalArgumentException("Failed to find ID");

    }

    @Override
    public String toString() {
        return "SlotBookingServiceImpl{" +
                "users=" + Arrays.toString(users) +
                ", slots=" + Arrays.toString(slots) +
                ", orders=" + Arrays.toString(orders) +
                '}';
    }
}
