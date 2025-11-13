public class SlotBookingService {
    private static final int STATUS_AVAILABLE = 0;
    private static final int STATUS_BOOKED = 1;


    private static final int MAX_SLOTS = 100;
    private static final int MAX_ERRORS_PER_SLOT = 5;
    private long[][] slotsArray = new long[MAX_SLOTS][6];
    private int slotCount = 0;

    private String[][] slotErrors = new String[MAX_SLOTS][MAX_ERRORS_PER_SLOT];
    private int[] errorCounts = new int[MAX_SLOTS];

    private static final int MAX_USERS = 50;
    private User[] usersArray = new User[MAX_USERS];
    private int userCount = 0;

    public void addUser(User user) {
        if (userCount >= MAX_USERS) {
            throw new RuntimeException("Лимит пользователей");
        }
        usersArray[userCount] = user;
        userCount++;
    }

    private User findUserById(long userId) {
        for (int i = 0; i < userCount; i++) {
            if (usersArray[i].getId() == userId) {
                return usersArray[i];
            }
        }
        return null;
    }

    public void addSlot(long id, long startAt, long endAt, int basePriceCents, long userId) {
        errorCounts[slotCount] = 0;

        if (startAt >= endAt) {
            addError(slotCount, "startAt должен быть > endAt");
        }

        if (basePriceCents < 0) {
            addError(slotCount, "basePriceCents должен быть больше >= 0");
        }

        User user = findUserById(userId);
        if (user == null) {
            addError(slotCount, "Пользователь не найден");
        }

        if (isOverlapping(startAt, endAt)) {
            addError(slotCount, "Слот перекрывается с существующими слотами");
        }

        slotsArray[slotCount][0] = id;
        slotsArray[slotCount][1] = startAt;
        slotsArray[slotCount][2] = endAt;
        slotsArray[slotCount][3] = basePriceCents;
        slotsArray[slotCount][4] = STATUS_AVAILABLE;
        slotsArray[slotCount][5] = userId;

        slotCount++;
    }

    // Проверка на перекрытие слотов
    private boolean isOverlapping(long newStart, long newEnd) {
        for (int i = 0; i < slotCount; i++) {
            if (slotsArray[i][4] == STATUS_AVAILABLE) {
                long existingStart = slotsArray[i][1];
                long existingEnd = slotsArray[i][2];

                if (newStart < existingEnd && newEnd > existingStart) {
                    return true;
                }
            }
        }
        return false;
    }

//    Поиск слотаоп index
    private int findSlotIndexById(long slotId) {
        for (int i = 0; i < slotCount; i++) {
            if (slotsArray[i][0] == slotId) {
                return i;
            }
        }
        return -1;
    }

    // Бронирование слота для конкретного пользователя
    public void bookSlotForUser(long slotId, long userId) {
        int index = findSlotIndexById(slotId);
        if (index == -1) {
            throw new EntityNotFoundException("Слот не найден");
        }

        // Проверка принадлежности слота пользователю
        if (slotsArray[index][5] != userId) {
            throw new ValidationException("Слот не принадлежит этому пользователю");
        }

        // Проверка статуса слота
        if (slotsArray[index][4] == STATUS_BOOKED) {
            throw new ValidationException("Слот уже забронирован");
        }

        slotsArray[index][4] = STATUS_BOOKED;
    }


    private void addError(int slotIndex, String message) {
        if (errorCounts[slotIndex] < MAX_ERRORS_PER_SLOT) {
            slotErrors[slotIndex][errorCounts[slotIndex]] = message;
            errorCounts[slotIndex]++;
        }
    }

    public long[][] getSlotsArray() { return slotsArray; }
    public int getSlotCount() { return slotCount; }
    public User[] getUsersArray() { return usersArray; }
    public int getUserCount() { return userCount; }
}
