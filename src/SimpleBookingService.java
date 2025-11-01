import java.util.Arrays;

public class SimpleBookingService implements SlotBookingService, SlotPricing {
    private User[] user;
    private Slot[] slots;
    private Order[] orders = new Order[5];

    public SimpleBookingService(User[] user, Slot[] slots) {
        this.user = user;
        this.slots = slots;
    }

    @Override
    public Order bookSlot(long userid, long slotid) {
        User user1 = User.returnById(userid, user);
        Slot slot1 = Slot.returnBySlot(slotid, slots);
        long cents = calculatePrice(user1, slot1);
        Order order = new Order(userid, slotid, System.currentTimeMillis(), cents, Order.Status.CREATED);
        slot1.setStatus(Slot.SlotStatus.BOOKED);
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) {
                orders[i] = order;
                break;
            }
        }
        return order;
    }

    @Override
    public Slot cancelOrder(long orderid) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] != null && orders[i].getId() == orderid) {
                long slotId = orders[i].getSlotId();
                Slot slot = Slot.returnBySlot(slotId, slots);
                orders[i] = null;
                System.out.println("Ордер удален");
                return slot;
            }
        }
        throw new IllegalArgumentException("Order not found: " + orderid);
    }

    @Override
    public long calculatePrice(User user, Slot slot) {
        long duration = slot.getEndAt() - slot.getStartAt();
        long durationHours = duration / (60 * 60 * 1000L);

        if (user.getPromoCode() == 0) {
            long price = durationHours * slot.getBasePriceCents();
            return price;
        } else {
            long priceWithPromo = durationHours * (slot.getBasePriceCents() - user.getPromoCode());
            return priceWithPromo;
        }
    }

    public void infoOrger(Order order) {
        Order orderX = null;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] != null && orders[i].getId() == order.getId()) {
                orderX = orders[i];
                break;
            }
        }
        if (orderX == null) {
            System.out.println("Ордера нету");
            return;
        }

        long userId = orderX.getUserId();
        long slotId = orderX.getSlotId();

        Slot slotA = Slot.returnBySlot(slotId, this.slots);
        User user1 = User.returnById(userId, this.user);

        System.out.println("=== Order Info ===");
        System.out.println("Order ID: " + orderX.getId());
        System.out.println("User ID: " + user1.getId() + ", Email: " + user1.getEmail() + " " + user1.getFullName());
        System.out.println("Slot ID: " + slotA.getId() + " (" + "Дата создания  " + (slotA.getStartAt()));
        System.out.println("Price: " + orderX.getPriceCents() + " cents");
        System.out.println("Status: " + orderX.getStatus());
    }
}

