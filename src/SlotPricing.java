public interface SlotPricing {
    int calculatePrice(long[][] slotRow);
    int calculatePriceWithPromo(long[][] slotRow, String promoCode);
}