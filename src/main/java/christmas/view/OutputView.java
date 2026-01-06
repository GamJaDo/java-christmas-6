package christmas.view;

import christmas.domain.Badge;
import christmas.domain.Benefit;
import christmas.domain.December;
import christmas.domain.OrderMenu;
import christmas.domain.OrderTotalAmount;
import christmas.domain.Visit;
import christmas.service.ChristmasService;
import java.util.List;

public class OutputView {

    private final ChristmasService christmasService = new ChristmasService();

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

    public OrderTotalAmount printTotalOrderAmountBeforeDiscount(List<OrderMenu> orderMenus) {
        int totalAmount = 0;
        System.out.println();
        for (OrderMenu orderMenu : orderMenus) {
            totalAmount += orderMenu.getPrice();
        }
        OrderTotalAmount orderTotalAmount = new OrderTotalAmount(totalAmount);
        System.out.println("<할인 전 총주문 금액>");
        System.out.printf("%,d원\n", orderTotalAmount.getOrderTotalAmount());

        return orderTotalAmount;
    }

    public void giveawayMenu(Benefit benefit, OrderTotalAmount orderTotalAmount) {
        System.out.println();
        System.out.println("<증정 메뉴>");
        if (orderTotalAmount.freeChampagne()) {
            System.out.println("삼페인 1개");
            benefit.setGiveawayEvent();
            return;
        }
        System.out.println("없음");
    }

    public void benefitDetails(Visit visit, Benefit benefit, List<OrderMenu> orderMenus) {
        if (December.isChristmasDay(visit.getVisit())) {
            benefit.calculateChristmasDiscount(visit.getVisit());
        }
        if (December.isWeekDay(visit.getVisit())) {
            int dissertCount = christmasService.countDissert(orderMenus);
            benefit.calculateWeekDaysDiscount(dissertCount);
        }
        if (December.isFreeDay(visit.getVisit())) {
            int mainCount = christmasService.countMain(orderMenus);
            benefit.calculateFreeDaysDiscount(mainCount);
        }
        if (December.isException(visit.getVisit())) {
            benefit.setExceptionDiscount();
        }
        benefit.calculateBenefitTotalAmount();
        printBenefitDetails(benefit);
    }

    public void printBenefitTotalAmount(Benefit benefit) {
        System.out.println();
        System.out.println("<총혜택 금액>");
        System.out.printf("-%,d원\n", benefit.getBenefitTotalAmount());
    }

    public void printEstimatedPaymentAmountAfterDiscount(Benefit benefit, OrderTotalAmount orderTotalAmount) {
        System.out.println();
        System.out.println("<할인 후 예상 결제 금액>");
        if (benefit.getGiveawayEvent() > 0) {
            System.out.printf("%,d원\n",
                orderTotalAmount.getOrderTotalAmount() - benefit.getBenefitTotalAmountWithoutGiveaway());
            return;
        }
        System.out.printf("%,d원\n", orderTotalAmount.getOrderTotalAmount());
    }

    public void printBadge(Benefit benefit) {
        System.out.println();
        System.out.println("<12월 이벤트 배지>");
        Badge badge = new Badge(0, 0, 0);
        currentBadge(benefit, badge);
        if (!badge.totalBadge()) {
            System.out.println("없음");
        }
        if (badge.getStar() == 1) {
            System.out.println("스타");
        }
        if (badge.getTree() == 1) {
            System.out.println("트리");
        }
        if (badge.getSanta() == 1) {
            System.out.println("산타");
        }
    }

    private void currentBadge(Benefit benefit, Badge badge) {
        if (badge.distinctionSanta(benefit.getBenefitTotalAmount())) {
            badge.currentSanta();
            return;
        }

        if (badge.distinctionTree(benefit.getBenefitTotalAmount())) {
            badge.currentTree();
            return;
        }

        if (badge.distinctionStar(benefit.getBenefitTotalAmount())) {
            badge.currentStar();
            return;
        }
    }

    private void printBenefitDetails(Benefit benefit) {
        System.out.println();
        System.out.println("<혜택 내역>");
        if (benefit.getBenefitTotalAmount() == 0) {
            System.out.println("없음");
        }
        if (!(benefit.getChristmasDiscount() == 0)) {
            System.out.printf("크리스마스 디데이 할인: -%,d원\n", benefit.getChristmasDiscount());
        }
        if (!(benefit.getWeekDaysDiscount() == 0)) {
            System.out.printf("평일 할인: -%,d원\n", benefit.getWeekDaysDiscount());
        }
        if (!(benefit.getFreeDaysDiscount() == 0)) {
            System.out.printf("주말 할인: -%,d원\n", benefit.getFreeDaysDiscount());
        }
        if (!(benefit.getExceptionDiscount() == 0)) {
            System.out.printf("특별 할인: -%,d원\n", benefit.getExceptionDiscount());
        }
        if (!(benefit.getGiveawayEvent() == 0)) {
            System.out.printf("증정 이벤트: -%,d원\n", benefit.getGiveawayEvent());
        }
    }
}
