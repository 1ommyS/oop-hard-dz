public class Order implements Identifiable, Validatable, SlotPricing {

    public enum Status {
        CREATED("Созданный"),
        PAID("Оплачиваемый"),
        CANCELLED("Отмененный");
        private String name;

        Status(String name) {
            this.name = name;
        }
    }

    private long id;
    private long userId;
    private long slotId;
    private long createdAt;
    private long priceCents;
    private Status status;

    public Order(long userId,long slotId, long createdAt, long priceCents, Status status) {
        this.id = IdGeneration.genId();
        this.userId = userId;
        this.slotId = slotId;
        this.createdAt = createdAt;
        this.priceCents = priceCents;
        this.status = status;
    }

    public static Order returnByOrder(long id,Order[] x) {
        for (Order order : x) {
            if (id == order.getId())
                return order;
        }
        throw new IllegalArgumentException("Ордер с таким ID нет " + id);
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        if (createdAt > System.currentTimeMillis()) {
            throw new OrderException("Дата создания не может быть в будущем");
        }
        this.createdAt = createdAt;
    }

    @Override
    public long getId() {
        return id;
    }

    public void setId(long id) {
        if (id < 0) throw new OrderException("ID не должен быть меньше 0");
        this.id = id;
    }

    public long getPriceCents() {
        return priceCents;
    }

    public void setPriceCents(int priceCents) {
        if (priceCents < 0) throw new OrderException("Оплата не может быть меньше 0");
        this.priceCents = priceCents;
    }

    public long getSlotId() {
        return slotId;
    }

    public void setSlotId(long slotId) {
        if (slotId <= 0) throw new OrderException("Slot ID не может быть меньше 0");
        this.slotId = slotId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public long getUserId() {
        return userId;
    }


    @Override
    public String toString() {
        return "Order{" +
                "createdAt=" + createdAt +
                ", iD=" + id +
                ", userId=" + userId +
                ", slotId=" + slotId +
                ", priceCents=" + priceCents +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean validate() {
        long now = System.currentTimeMillis() / 1000;
        if (createdAt > now) throw new OrderException("Дата создания не может быть меньше текущего времени");
        if (priceCents < 0) throw new OrderException("Оплата не может быть меньше 0");
        if (userId <= 0) throw new OrderException("User ID не существует");
        if (slotId <= 0) throw new OrderException("Slot ID не существует");
        return true;
    }

    //нельзя бронировать заказы которые начались давно или уже идут
    public static boolean validateBookingTime(long start) {
        long now = System.currentTimeMillis();
        if (start <= now) {
            throw new IllegalArgumentException("Нельзя использовать слоты уже которые прошли или идут");
        }
        return true;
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

}
