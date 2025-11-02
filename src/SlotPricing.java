public interface SlotPricing {

    int calculatePrice(int price, long start, long end);

    int calculatePricePromoCode(int price, long start, long end, String promoCode);
}
