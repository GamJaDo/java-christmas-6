package christmas.domain;

public class OrderMenu {

    private final String name;
    private final int count;
    private final int price;
    private final MenuCategory menuCategory;

    public OrderMenu(String name, String count, int price, MenuCategory menuCategory) {
        this.name = name;
        validateCount(count);
        this.count = Integer.parseInt(count);
        this.price = this.count * price;
        this.menuCategory = menuCategory;
    }

    private void validateCount(String count) {
        if (Integer.parseInt(count) < 1) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        }
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getPrice() {
        return price;
    }

    public MenuCategory getMenuCategory() {
        return menuCategory;
    }
}
