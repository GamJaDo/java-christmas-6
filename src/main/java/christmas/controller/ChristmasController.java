package christmas.controller;

import christmas.domain.Benefit;
import christmas.domain.Menu;
import christmas.domain.OrderMenu;
import christmas.domain.OrderTotalAmount;
import christmas.domain.Visit;
import christmas.service.ChristmasService;
import christmas.view.InputView;
import christmas.view.OutputView;
import java.util.List;

public class ChristmasController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final ChristmasService christmasService = new ChristmasService();

    public void run() {
        List<Menu> menus = christmasService.menusInit();

        outputView.printHello();
        Visit visit = readVisitTry();
        List<OrderMenu> orderMenus = readOrderMenusTry(menus);

        outputView.printPreview(visit);
        outputView.printOrder(orderMenus);

        Benefit benefit = new Benefit(0, 0, 0, 0, 0);
        OrderTotalAmount orderTotalAmount = outputView.printTotalOrderAmountBeforeDiscount(orderMenus);
        outputView.giveawayMenu(benefit, orderTotalAmount);
        outputView.benefitDetails(visit, benefit, orderMenus);
        outputView.printBenefitTotalAmount(benefit);
        outputView.printEstimatedPaymentAmountAfterDiscount(benefit, orderTotalAmount);
        outputView.printBadge(benefit);
    }

    private Visit readVisitTry() {
        while (true) {
            try {
                return inputView.readVisit();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<OrderMenu> readOrderMenusTry(List<Menu> menus) {
        while (true) {
            try {
                return inputView.readOrderMenus(menus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
