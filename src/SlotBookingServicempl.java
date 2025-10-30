import java.time.LocalDate;
import java.util.Arrays;

public class SlotBookingServicempl implements SlotBookingService {
    private final Slot[] slots;
    private final Order[] orders;
    private final User[] users;

    public SlotBookingServicempl(Slot[] slots, Order[] orders, User[] users) {
        this.slots = slots;
        this.orders = orders;
        this.users = users;
    }

    @Override
    public Order[] bookSlot(long userId, long slotId) {

        for (int i = 0; i <= slots.length; i++) {
            if (slots[i].getSlotId() == slotId && slots[i].getStatus() == SlotStatus.AVAILABLE) {
                slots[i].setStatus(SlotStatus.BOOKED);
                orders[i] = new Order(IdGenerator.generateId(), userId, slotId, LocalDate.now(), 100, OrderStatus.CREATED, users, slots);
                System.out.println(orders[i]);
                break;
            }
        }
        return orders;
    }

    @Override
    public Order[] cancelOrder(long orderId) {
        for (int i = 0; i <= orders.length; i++) {
            if (orders[i].getOrderid() == orderId) {
                slots[i].setStatus(SlotStatus.AVAILABLE);
                orders[i] = null;
                System.out.println(orders[i]);
                break;
            }
        }
        return orders;
    }

    @Override
    public String toString() {
        return "SlotBookingServicempl{" +
                "slots=" + Arrays.toString(slots) +
                ", orders=" + Arrays.toString(orders) +
                '}';
    }
}
