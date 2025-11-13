//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SlotBookingService service = new SlotBookingService();
        FixedPricing pricing = new FixedPricing();

//        Добавляем пользователя
        User user = new User(
                1,
                "user@example.com",
                "Иван Иванов",
                System.currentTimeMillis()
        );
        System.out.println(user);

        service.addUser(user);
        System.out.println("Пользователь добавлен: " + user.getFullName());

//        Добавляем слот
        try {
            service.addSlot(
                    100,
                    1735689600000L,
                    1735693200000L,
                    1000,
                    user.getId()
            );
            System.out.println("Слот добавлен успешно.");
        } catch (Exception e) {
            System.err.println("Ошибка при добавлении слота: " + e.getMessage());
        }

//        Бронируем слот
        try {
            service.bookSlotForUser(100, user.getId());
            System.out.println("Слот успешно забронирован пользователем.");
        } catch (Exception e) {
            System.err.println("Ошибка при бронировании: " + e.getMessage());
        }

        // Пытаемся забронировать уже занятый слот
        try {
            service.bookSlotForUser(100, user.getId());
        } catch (Exception e) {
            System.err.println("Повторное бронирование: " + e.getMessage());
        }

//        Пытаемся забронировать слот от имени другого пользователя
        try {
            service.bookSlotForUser(100, 999L);
        } catch (Exception e) {
            System.err.println("Бронирование от чужого имени: " + e.getMessage());
        }

        System.out.println("\nТекущие слоты в системе:");
        long[][] slots = service.getSlotsArray();
        int count = service.getSlotCount();
        for (int i = 0; i < count; i++) {
            long id = slots[i][0];
            long startAt = slots[i][1];
            long endAt = slots[i][2];
            int price = (int) slots[i][3];
            int status = (int) slots[i][4];
            long userId = slots[i][5];
            String statusStr = (status == 0) ? "AVAILABLE" : "BOOKED";

            System.out.printf(
                    "ID: %d, Start: %d, End: %d, Price: %d коп., Status: %s, UserID: %d%n",
                    id, startAt, endAt, price, statusStr, userId
            );
        }
    }
}