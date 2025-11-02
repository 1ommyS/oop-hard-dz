public interface ServiceBookable {

    public Order bookSlot(long userId, long slotId);

    public void cancelOrder(long orderId);
}
