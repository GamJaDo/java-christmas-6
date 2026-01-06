package christmas.service;

import christmas.domain.Menu;
import christmas.domain.MenuCategory;
import christmas.domain.OrderMenu;
import java.util.ArrayList;
import java.util.List;

public class ChristmasService {

    public List<Menu> menusInit() {
        List<Menu> menus = new ArrayList<>();

        menus.add(new Menu("양송이수프", 6000, MenuCategory.APPETIZER));
        menus.add(new Menu("타파스", 5500, MenuCategory.APPETIZER));
        menus.add(new Menu("시저샐러드", 8000, MenuCategory.APPETIZER));

        menus.add(new Menu("티본스테이크", 55000, MenuCategory.MAIN));
        menus.add(new Menu("바비큐립", 54000, MenuCategory.MAIN));
        menus.add(new Menu("해산물파스타", 35000, MenuCategory.MAIN));
        menus.add(new Menu("크리스마스파스타", 25000, MenuCategory.MAIN));

        menus.add(new Menu("초코케이크", 15000, MenuCategory.DESSERT));
        menus.add(new Menu("아이스크림", 6000, MenuCategory.DESSERT));

        menus.add(new Menu("제로콜라", 3000, MenuCategory.DESSERT));
        menus.add(new Menu("레드와인", 60000, MenuCategory.DESSERT));
        menus.add(new Menu("샴페인", 25000, MenuCategory.DESSERT));

        return menus;
    }

    public int existenceMenu(String menuName, List<Menu> menus) {
        for (Menu menu : menus) {
            if (menuName.equals(menu.getName())) {
                return menu.getPrice();
            }
        }
        throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
    }

    public MenuCategory getMenuCategory(String menuName, List<Menu> menus) {
        for (Menu menu : menus) {
            if (menuName.equals(menu.getName())) {
                return menu.getMenuCategory();
            }
        }
        return null;
    }

    public int countDissert(List<OrderMenu> orderMenus) {
        int dissertCount = 0;
        for (OrderMenu orderMenu : orderMenus) {
            if (orderMenu.getMenuCategory().equals(MenuCategory.DESSERT)) {
                dissertCount += 1;
            }
        }
        return dissertCount;
    }

    public int countMain(List<OrderMenu> orderMenus) {
        int mainCount = 0;
        for (OrderMenu orderMenu : orderMenus) {
            if (orderMenu.getMenuCategory().equals(MenuCategory.MAIN)) {
                mainCount += 1;
            }
        }
        return mainCount;
    }
}
