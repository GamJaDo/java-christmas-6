package christmas.domain;

public class OrderTotalAmount {

    private final int orderTotalAmount;

    public OrderTotalAmount(int orderTotalAmount) {
        this.orderTotalAmount = orderTotalAmount;
    }

    public int getOrderTotalAmount() {
        return orderTotalAmount;
    }

    public boolean freeChampagne() {
        return 12000 < orderTotalAmount;
    }
}
