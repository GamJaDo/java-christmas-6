package christmas.domain;

public class OrderMenu {

    private final String name;
    private final int price;
    private final int count;

    public OrderMenu(String name, int price, int count) {
        this.name = name;
        this.price = price;
        this.count = count;
    }
}
