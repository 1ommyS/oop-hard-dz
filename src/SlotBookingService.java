import java.util.Objects;

public class SlotBookingService implements Interactive {
    private static User[] users = new User[10];
    private static Slot[] slots = new Slot[8];
    private static Order[] orders = new Order[5];

    private final String monthlyPromo = "babapupu";
    private final int promoDiscountPercent = 10;

    public SlotBookingService(User[] users, Slot[] slots, Order[] orders) {
        this.users = users;
        this.slots = slots;
        this.orders = orders;
    }

    public void bookSlot(long userId, long slotId) {
        if (!idsExist(userId, slotId, slots, orders))
            throw new InvalidInputException("Cлот или пользователь не существует");

        boolean hasPromo = false;
        int price = 0;

        for (User u : users) {
            if (u.getId() == userId) {
                hasPromo = Objects.equals(u.getPromoCode(), monthlyPromo);
                break;
            }
        }

        for (Slot s : slots) {
            if (s.getId() == slotId) {
                if (!hasNoOverlap(slots, s.getStartAt(), s.getEndAt())) {
                    throw new InvalidInputException("Время выбранного слота пересекается с другим");
                }
                s.reserveSlot();
                price = hasPromo ? s.discountPrice(s.getBasePriceCents(), promoDiscountPercent) : s.basicPrice(s.getBasePriceCents());
                break;
            }
        }

        Order newOrder = createOrder(price, userId, slotId);
        addOrder(orders, newOrder);
    }

    public void cancelOrder(long orderId) {
        for (Order o : orders) {
            if (o.getId() == orderId) {
                o.cancelOrder();
                break;
            }
        }
    }

    private Order createOrder(int priceCents, long userId, long slotId) {
        return new Order(userId, slotId, System.currentTimeMillis(), priceCents);
    }

    private void addOrder(Order[] orders, Order newOrder) {
        for (int i = 0; i <= orders.length; i++) {
            if (orders[i] == null) {
                orders[i] = newOrder;
                return;
            }
        }
        throw new OutOfQueueLimitException("Очередь заполнена");
    }

    private boolean idsExist(long userId, long slotId, Slot[] slots, Order[] orders) {
        boolean userExist = false;
        boolean slotExist = false;

        for (Slot slot : slots) {
            for (Order order : orders) {
                if (order.getUserId() == userId) userExist = true;
                if (order.getSlotId() == slotId) slotExist = true;
            }
        }
        return userExist && slotExist;
    }

    private boolean hasNoOverlap(Slot[] slots, long slotStart, long slotEnd) {
        boolean limit1Overlap, limit2Overlap;

        //Если любой из slotStart и slotEnd входит в пределы существующих периодов, тогда 2 периода перекрываются.
        for (Slot slot : slots) {
            limit1Overlap = (slot.getStartAt() < slotStart) && (slot.getEndAt() > slotStart);
            limit2Overlap = (slot.getStartAt() < slotEnd) && (slot.getEndAt() > slotEnd);
            if (limit1Overlap || limit2Overlap) return false;
        }

        return true;
    }
}
