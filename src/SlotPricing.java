public interface SlotPricing {
    int basicPrice(int basePriceCents);

    int discountPrice(int basePriceCents, int discountPercent);
}
