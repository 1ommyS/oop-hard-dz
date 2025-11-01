package service;

import contracts.Identifiable;
import contracts.SlotBookingService;
import entities.*;
import exceptions.service.ex.EntityNotFoundException;
import exceptions.service.ex.SlotOverlapException;
import helpers.DataFormatter;

import java.util.Arrays;

public class SlotBookingServiceImpl implements SlotBookingService {
    private static final int START_LENGTH = 25;
    private static User[] users = new User[START_LENGTH];
    private static Slot[] slots = new Slot[START_LENGTH];
    private static Order[] orders = new Order[START_LENGTH];
    private static int ordersSize = 0;

    @Override
    public Order bookSlot(long userId, long slotId) {
        User targetUser = (User) findById(users, userId);
        Slot targetSlot = (Slot) findById(slots, slotId);
        int price = countPrice(targetUser, targetSlot);
        Order newOrder = createOrder(price, userId, slotId);
        addOrder(newOrder);
        return newOrder;
    }

    @Override
    public void cancelOrder(long orderId) {
        Order targetOrder = (Order) findById(orders, orderId);
        targetOrder.setStatus(Order.Status.CANCELLED);
    }

    @Override
    public boolean isTimeAvailable(long startAt, long endAt) {
        for (Slot slot : slots) {
            if (extractSlotDate(slot.getStartAt()).equals(extractSlotDate(startAt))) {
                if (!hasNoTimeOverlap(slot, startAt, endAt)) {
                    return false;
                }
            }
        }
        return true;
    }

    // Вспомогательные методы:

    private Identifiable findById(Identifiable[] entities, long findId) {
        for (Identifiable entity : entities) {
            if (entity != null && entity.getId() == findId) {
                return entity;
            }
        }
        throw new EntityNotFoundException(entities.getClass().getComponentType().getSimpleName(), findId);
    }

    private int countPrice(User user, Slot slot) {
        boolean hasPromo = user.isActivePromo();
        return slot.slotPricing(hasPromo);
    }

    private Order createOrder(int price, long userId, long slotId) {
        Order order = new Order();
        order.setPriceCents(price);
        order.setUserId(userId);
        order.setSlotId(slotId);
        order.isValid();
        return order;
    }

    private Slot createSlot(long startAt, long endAt) {
        if (this.isTimeAvailable(startAt, endAt)) {
            Slot slot = new Slot();
            slot.setStartAt(startAt);
            slot.setEndAt(endAt);
            return slot;
        }
        throw new SlotOverlapException();
    }

    private void addOrder(Order order) {
        if (ordersSize == orders.length) {
            orders = Arrays.copyOf(orders, ordersSize + START_LENGTH);
        }
        orders[ordersSize++] = order;
    }

    // проверяет пересечения по времени у двух слотов
    private boolean hasNoTimeOverlap(Slot slot, long startAt, long endAt) {
        return endAt <= slot.getStartAt() ||
               startAt >= slot.getEndAt();
    }

    // возвращает подстраку: год-мес-день
    private String extractSlotDate(long startAt) {
        String dateTimeSlot = DataFormatter.formatDate(startAt);
        return dateTimeSlot.substring(0, dateTimeSlot.indexOf('T'));
    }
}