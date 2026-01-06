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
        System.out.println("<주문 메뉴>");
        for (OrderMenu orderMenu : orderMenus) {
            System.out.println(orderMenu.getName() + " " + orderMenu.getCount() + "개");
        }
    }

    public int printTotalOrderAmountBeforeDiscount(List<OrderMenu> orderMenus) {
        int totalAmount = 0;
        System.out.println();
        for (OrderMenu orderMenu : orderMenus) {
            totalAmount += orderMenu.getPrice();
        }
        System.out.println("<할인 전 총주문 금액>");
        System.out.printf("%,d원", totalAmount);

        return totalAmount;
    }

    public void giveawayMenu(int totalAmount) {
        System.out.println();
        if (totalAmount > 120000) {
            System.out.println("삼페인 1개");
            return;
        }
        System.out.println("없음");
    }
}
