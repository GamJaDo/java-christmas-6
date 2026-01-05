package christmas.view;

import camp.nextstep.edu.missionutils.Console;
import christmas.domain.Visit;

public class InputView {

    public Visit readVisit() {
        System.out.println("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");
        String visit = Console.readLine();

        return new Visit(visit);
    }
}
