package christmas.domain;

public class Visit {

    private final int visit;

    public Visit(String visit) {
        validateDigit(visit);
        validateVisitSize(Integer.parseInt(visit));
        this.visit = Integer.parseInt(visit);
    }

    public int getVisit() {
        return visit;
    }

    private void validateDigit(String visit) {
        if (!visit.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }

    private void validateVisitSize(int visit) {
        if (visit < 1 || visit > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }
}
