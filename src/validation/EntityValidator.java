package validation;

import exceptions.validation.ex.*;

public class EntityValidator {
    private static final int MIN_USERNAME_LENGTH = 3;

    public static boolean isUserValid(String email, String fullName, long createdAt) {
        return isValidEmail(email) &&
               isValidName(fullName) &&
               isValidCreatedDate(createdAt);
    }

    public static boolean isSlotValid(long startAt, long endAt, int basePriceCents) {
        return (isRequireBefore(startAt, endAt) &&
                isPositive(basePriceCents));
    }

    public static boolean isOrderValid(long createdAt, int priceCents) {
        return isValidCreatedDate(createdAt) &&
               isPositive(priceCents);

    }

    private static boolean isValidEmail(String email) {
        notBlank(email);
        if (!email.matches(".+@.+")) {
            throw new EmailValidationException();
        }
        return true;
    }

    private static boolean isValidName(String fullName) {
        notBlank(fullName);
        if (fullName.length() < MIN_USERNAME_LENGTH) {
            throw new InvalidNameException();
        }
        return true;
    }

    private static boolean isValidCreatedDate(long createdAt) {
        if (createdAt > System.currentTimeMillis()) {
            throw new DateException("Дата создания не может быть в будущем.");
        }
        return true;
    }

    private static void notBlank(String str) {
        if (str == null || str.isBlank()) {
            throw new EmptyStringException();
        }
    }

    private static boolean isRequireBefore(long startAt, long endAt) {
        if (startAt > endAt) {
            throw new DateException("Неверный промежуток времени");
        }
        return true;
    }

   private static boolean isPositive(int priceCents) {
        if (priceCents < 0) {
            throw new InvalidPriceException();
        }
        return true;
   }
}