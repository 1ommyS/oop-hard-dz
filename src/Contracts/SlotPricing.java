package Contracts;

import Domain.Slot;
import Domain.User;

public interface SlotPricing {

    int calculateSlotPrice(Slot slot, User user);


}
