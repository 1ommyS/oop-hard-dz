import java.time.LocalDate;
import java.time.LocalDateTime;

public class validateParams {
    private static User[] users;
    private static Slot[] slots;

    public validateParams(User[] users, Slot[] slots) {
        this.users = users;
        this.slots = slots;
    }

    public static void validateEmail(String email) {
        if (!email.matches("^[a-zA-Z0-9._-]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}") && email != null)
            throw new EmailInvalidException("Неккоректный email");
    }

    public static void validateName(String fullname) {
        if (fullname.length() < 2)
            throw new FullNameInvalidException("Неккоректное имя");
    }

    public static void validateDate(LocalDate createdAt) {
        if (createdAt.isAfter(LocalDate.now()))
            throw new ClockInvalidException("Такое время еще не наступило");
    }

    public static void validateDeliveryTime(LocalDateTime startAt, LocalDateTime endAt) {
        if (startAt.isAfter(endAt))
            throw new TimeDeliveryException("Неккоректное время доставки");
    }

    public static void validatePrice(float basePriceCents) {
        if (basePriceCents <= 0)
            throw new BasePriceException("Цена не может быть <= 0");
    }

    public static void validateId(long userId, long slotId) {
        for (int i = 0; i <= users.length; i++) {
            if (userId != users[i].getUserId())
                throw new IdInvalidException("Пользователя с таким айди не существует");
            break;
        }

        for (int i = 0; i <= slots.length; i++) {
            if (slotId != slots[i].getSlotId())
                throw new IdInvalidException("Слота с таким айди не существует");
            break;
        }

    }


}
