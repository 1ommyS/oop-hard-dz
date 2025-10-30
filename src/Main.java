import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        User[] users = {new User(LocalDate.of(2008, 12, 28), "dinar2.sharafutdinov@yandex.ru", "Динар",
                IdGenerator.generateId(), "npc"),
                new User(LocalDate.of(2008, 11, 28), "dinar.sharafutdinov@yandex.ru", "Дар",
                        IdGenerator.generateId(), "npc"),new User(LocalDate.of(2008, 12, 28), "dinar2.sharafutdinov@yandex.ru", "Динар",
                IdGenerator.generateId(), "np21")
        };

        Slot[] slot = {new Slot(IdGenerator.generateId(), LocalDateTime.of(2025, 11, 1, 10, 00),
                LocalDateTime.of(2025, 11, 1, 12, 00), 100, SlotStatus.AVAILABLE, users),
                new Slot(IdGenerator.generateId(), LocalDateTime.of(2025, 11, 1, 15, 00),
                        LocalDateTime.of(2025, 11, 1, 17, 00), 150, SlotStatus.AVAILABLE, users)
        };

        validateParams validate = new validateParams(users, slot);


        SlotBookingServicempl slots = new SlotBookingServicempl(slot, new Order[10], users);

        System.out.println(slot[1].finalPrice(slot[1].getBasePriceCents()));

        System.out.println(slot[1]);

        System.out.println(users[0]);

        slots.bookSlot(1, 4);

        System.out.println(slot[0]);

        slots.cancelOrder(6);

        System.out.println(slot[0]);





    }
}