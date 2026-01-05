package christmas.view;

import camp.nextstep.edu.missionutils.Console;
import christmas.domain.OrderMenu;
import christmas.domain.Visit;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public Visit readVisit() {
        System.out.println("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");
        String visit = Console.readLine();

        return new Visit(visit);
    }

    public List<OrderMenu> readOrderMenus() {
        System.out.println("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)");
        String orderMenus = Console.readLine();

        validateHasComma(orderMenus);
        List<String> commaDivision = Arrays.stream(orderMenus.split(",")).toList();
        for (String hyphenDivision : commaDivision) {
            validateHasHyphen(hyphenDivision);
        }

    }

    private void validateHasComma(String orderMenus) {
        if (!orderMenus.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 쉼표(,)로 메뉴를 구분해주세요.");
        }
    }

    private void validateHasHyphen(String item) {
        if (!item.contains("-")) {
            throw new IllegalArgumentException("[ERROR] 하이픈(-)으로 메뉴와 개수를 구분해주세요.");
        }
    }
}
