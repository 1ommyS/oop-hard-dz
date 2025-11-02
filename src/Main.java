

public class Main {
    public static void main(String[] args) {

        User[] users = {
                new User("mmm@mail.ru", "Mister", 1222323132, "GDCX8263HH"),
                new User("sss@mail.ru", "Mister2", 1222121234, "SAFSAAQQQQ"),
                new User("fff@mail.ru", "Mister3", 1222233222, "JJAAKKKKKL")
        };


        Slot[] slots = {
                new Slot(1222100000, 1222200000, 230),
                new Slot(1222200000, 1222300000, 230),
                new Slot(1222300000, 1222400000, 230),
                new Slot(1222400000, 1222500000, 230)
        };



        Order[] orders = {
                new Order(2, 1, 250),
                new Order(1, 2, 250),
        };


        SlotBookingService slotBookingService = new SlotBookingService(users, slots, orders);

        slotBookingService.orderNew(new Order(3, 1, 250));

        System.out.println();

    }
}