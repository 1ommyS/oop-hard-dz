public class PromoPrice implements SlotPricing {

    @Override
    public int calculatePrice(int price, long start, long end) {
        return 0;
    }

    @Override
    public int calculatePricePromoCode(int price, long start, long end, String promoCode) {
        if (promoCode != null) {
            return (int) (price * 0.5);
        }
        return 0;
    }
}
