package christmas.controller;

import christmas.domain.Menu;
import christmas.service.ChristmasService;
import java.util.List;

public class ChristmasController {

    private final ChristmasService christmasService;

    public ChristmasController(ChristmasService christmasService) {
        this.christmasService = christmasService;
    }

    public void run() {
        List<Menu> menus = christmasService.menusInit();
    }
}
