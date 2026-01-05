package christmas.domain;

public class Visit {

    private final int visit;

    public Visit(String visit) {
        validateVisitSize(visit);
        this.visit = Integer.parseInt(visit);
    }

    public int getVisit() {
        return visit;
    }

    private void validateVisitSize(String visit) {
        if (Integer.parseInt(visit) < 1 || Integer.parseInt(visit) > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }
}
