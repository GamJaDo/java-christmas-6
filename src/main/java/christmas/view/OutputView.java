package christmas.view;

import christmas.domain.OrderMenu;
import christmas.domain.Visit;
import java.util.List;

public class OutputView {

    public void printHello() {
        System.out.println("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.");
    }

    public void printPreview(Visit visit) {
        System.out.println("12월 " + visit.getVisit() + "일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!");
    }

    public void printOrder(List<OrderMenu> orderMenus) {
        System.out.println();
        for (OrderMenu orderMenu : orderMenus) {
            System.out.println(orderMenu.getName() + " " + orderMenu.getCount() + "개");
        }
    }
}
