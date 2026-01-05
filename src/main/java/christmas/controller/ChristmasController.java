package christmas.controller;

import christmas.domain.Menu;
import christmas.domain.OrderMenu;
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
        /*
        List<Menu> menus = christmasService.menusInit();

        outputView.hello();
        Visit visit = readVisitTry();

         */
        List<OrderMenu> orderMenus = readOrderMenusTry();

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

    private List<OrderMenu> readOrderMenusTry() {
        while (true) {
            try {
                return inputView.readOrderMenus();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
