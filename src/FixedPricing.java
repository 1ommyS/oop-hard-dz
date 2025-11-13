public class FixedPricing implements SlotPricing {
    @Override
    public int calculatePrice(long[][] slotRow) {
        return (int) slotRow[0][3];
    }

    @Override
    public int calculatePriceWithPromo(long[][] slotRow, String promoCode) {
        int price = (int) slotRow[0][3];
        if ("DISCOUNT10".equals(promoCode)) {
            return price * 90 / 100;
        }
        return price;
    }
}