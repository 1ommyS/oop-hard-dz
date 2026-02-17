package Validators;

import Exceptions.WrongSlotParamsException;

public class SlotValidator {
    public static void ValidateSlotDate(int startAt, int endAt) {
        if (startAt >= endAt) throw new WrongSlotParamsException("the start date cannot be later than the end date");
    }

    public static void ValidateSlotPrice(int price) {
        if (price < 0) throw new WrongSlotParamsException("the price cannot be negative");
    }

    public static void ValidateSlotParams (int startAt, int endAt, int price) {
        ValidateSlotDate(startAt, endAt);
        ValidateSlotPrice(price);
    }
}
