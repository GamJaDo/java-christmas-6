package christmas.view;

import camp.nextstep.edu.missionutils.Console;
import christmas.domain.Menu;
import christmas.domain.MenuCategory;
import christmas.domain.OrderMenu;
import christmas.domain.Visit;
import christmas.service.ChristmasService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class InputView {

    private final ChristmasService christmasService = new ChristmasService();

    public Visit readVisit() {
        System.out.println("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");
        String visit = Console.readLine();

        return new Visit(visit);
    }

    public List<OrderMenu> readOrderMenus(List<Menu> menus) {
        List<OrderMenu> orderMenus = new ArrayList<>();
        System.out.println("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)");
        String order = Console.readLine();

        validateHasComma(order);
        List<String> commaDivisions = Arrays.stream(order.split(",")).toList();
        for (String commaDivision : commaDivisions) {
            validateHasHyphen(commaDivision);
            String[] hyphenDivision = commaDivision.split("-");
            int price = christmasService.existenceMenu(hyphenDivision[0], menus);
            MenuCategory menuCategory = christmasService.getMenuCategory(hyphenDivision[0], menus);
            OrderMenu orderMenu = new OrderMenu(hyphenDivision[0], hyphenDivision[1], price, menuCategory);

            validateDuplicationOrderMenu(orderMenu, orderMenus);
            orderMenus.add(orderMenu);
        }

        return orderMenus;
    }

    private void validateHasComma(String orderMenus) {
        if (!orderMenus.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        }
    }

    private void validateHasHyphen(String item) {
        if (!item.contains("-")) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        }
    }

    private void validateDuplicationOrderMenu(OrderMenu target, List<OrderMenu> orderMenus) {
        for (OrderMenu orderMenu : orderMenus) {
            if (target.getName().equals(orderMenu.getName())) {
                throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
            }
        }
    }
}
