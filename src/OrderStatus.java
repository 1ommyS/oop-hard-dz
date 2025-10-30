public enum OrderStatus {
    CREATED("Создан"),
    Paid("Оплачен"),
    CANSELLED("Отменен");

    String value;

    OrderStatus(String value) {
        this.value = value;
    }
}
