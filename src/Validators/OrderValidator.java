package Validators;

import Exceptions.WrongOrderParamsException;

public class OrderValidator {
    private static final int NOW = 3;
    public static void validateId(int userId, int slotId) {
        if (userId <0 || slotId < 0) throw new WrongOrderParamsException("input userId and slotId");
    }

    public static void validateDate(int startAt) {
        if (NOW > startAt) throw new WrongOrderParamsException("Incorrect order date");
    }
    public static void validatePriceCents(int price) {
        if (price < 0) throw new WrongOrderParamsException("Incorrect order price");
    }

    public static void validateOrder(int userId, int slotID, int startAt, int price) {
        validateId(userId, slotID);
        validateDate(startAt);
    }
}
