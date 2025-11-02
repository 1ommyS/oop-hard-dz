

public class SlotBookingService implements ServiceBookable {

    private static int num = 10;
    private static User[] users = new User[num];
    private static Slot[] slots = new Slot[num];
    private static Order[] orders = new Order[num];
    private PromoPrice pricing;

    public SlotBookingService(User[] users, Slot[] slots, Order[] orders) {
        this.users = users;
        this.slots = slots;
        this.orders = orders;
    }

    @Override
    public Order bookSlot(long userId, long slotId) {

        User user = FUser(userId);
        Slot slot = FSlot(slotId);

        int price = pricing.calculatePricePromoCode(slot.getBasePriceCent(), slot.getStartAt(), slot.getEndAt(), user.getPromoCode());
        Order order = new Order(userId, slotId, price);
        slot.setStatus(Slot.Status.BOOKED);

        orderNew(order);
        return null;
    }

    public void orderNew(Order order) {

        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) {
                orders[i] = order;
            }
        }
    }

    public User FUser(long id) {
        for (User usr : users) {
            if (usr != null && usr.getId() == id) {
                return usr;
            }
        }
        throw new EntityException("User");
    }

    public Slot FSlot(long id) {
        for (Slot slot : slots) {
            if (slot != null && slot.getId() == id) {
                return slot;
            }
        }
        throw new EntityException("Slot");
    }

    @Override
    public void cancelOrder(long orderId) {

    }
}
