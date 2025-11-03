public class BookingFieldsValidator {
    //Утилиты
    private static long counter = 0;

    public static long nextId() {
        return counter++;
    }

    private static boolean notBlank(String str) {
        return (str.trim().length() != 0);
    }

    private static boolean isRequireBefore(long start, long end) {
        return start < end;
    }

    private static boolean isPositive(int price) {
        return price > 0;
    }
    //Конец утилит

    //Для User
    public static void isUserValid(String mailStr, String fullName, long createdAt, long now) {
        if (!isMailValid(mailStr)) throw new InvalidInputException("Неверная почта");
        if (!isFullNameValid(fullName)) throw new InvalidInputException("Неверное имя");
        if (!isUserTimeValid(createdAt, now)) throw new InvalidInputException("Неверное время");
    }

    public static boolean isMailValid(String mailStr) {
        return (notBlank(mailStr) && mailStr.contains("@"));
    }

    public static boolean isFullNameValid(String fullName) {
        return fullName.length() >= 6;
    }

    public static boolean isUserTimeValid(long createdAt, long now) {
        return isRequireBefore(createdAt, now);
    }

    //Для Slot
    public static void isSlotValid(long startAt, long endAt, int basePriceCents) {
        if (!isSlotTimeValid(startAt, endAt)) throw new InvalidInputException("Неверное время");
        if (!isBasePriceValid(basePriceCents)) throw new InvalidInputException("Цена отрицательна");
    }

    /* Не знаю как оставить в валидаторе. Сейчас лежит в сервисе.
    public static boolean hasNoOverlap(Slot[] slots, long slotStart, long slotEnd) {
        boolean limit1Overlap, limit2Overlap;

        //Если любой из slotStart и slotEnd входит в пределы существующих периодов, тогда 2 периода перекрываются.
        for (Slot s : slots) {
            limit1Overlap = (s.getStartAt() <= slotStart) && (s.getEndAt() >= slotStart);
            limit2Overlap = (s.getStartAt() <= slotEnd) && (s.getEndAt() >= slotEnd);
            if (limit1Overlap || limit2Overlap) return false;
        }

        return true;
    }
    */

    public static boolean isSlotTimeValid(long startAt, long endAt) {
        return isRequireBefore(startAt, endAt);
    }

    public static boolean isBasePriceValid(int basePriceCents) {
        return isPositive(basePriceCents);
    }


    //Для Order
    public static void isOrderValid(long createdAt, long now, int priceCents) {
        if (!isOrderTimeValid(createdAt, now)) throw new InvalidInputException("Неверное время");
        if (!isOrderPriceValid(priceCents)) throw new InvalidInputException("Цена отрицательна");
    }

    /* Не знаю как оставить в валидаторе. Сейчас лежит в сервисе.
    public static boolean idsExist(long userId, long slotId, Slot[] slots, Order[] orders) {
        boolean userExist = false;
        boolean slotExist = false;

        for (Slot s : slots) {
            for (Order o : orders) {
                if (o.getUserId() == userId) userExist = true;
                if (o.getSlotId() == slotId) slotExist = true;
            }
        }
        return userExist && slotExist;
    }
    */

    public static boolean isOrderTimeValid(long createdAt, long now) {
        return isRequireBefore(createdAt, now);
    }

    public static boolean isOrderPriceValid(int priceCents) {
        return isPositive(priceCents);
    }
}
