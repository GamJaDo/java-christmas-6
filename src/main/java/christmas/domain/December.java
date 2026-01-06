package christmas.domain;

import java.util.List;

public enum December {
    CHRISTMAS_D_DAY(List.of("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13",
        "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25")),
    WEEK_DAYS(List.of("3", "4", "5", "6", "7", "10", "11", "12", "13", "14", "17", "18", "19", "20",
        "21", "24", "25", "26", "27", "28", "31")),
    FREE_DAYS(List.of("1", "2", "8", "9", "15", "16", "22", "23", "29", "30")),
    EXCEPTION(List.of("3", "10", "17", "24", "25", "31"));

    private final List<String> days;

    December(List<String> days) {
        this.days = days;
    }

    public List<String> getDays() {
        return days;
    }

    public static boolean isChristmasDay(int visit) {
        return CHRISTMAS_D_DAY.days.contains(String.valueOf(visit));
    }

    public static boolean isWeekDay(int visit) {
        return WEEK_DAYS.days.contains(String.valueOf(visit));
    }

    public static boolean isFreeDay(int visit) {
        return FREE_DAYS.days.contains(String.valueOf(visit));
    }

    public static boolean isException(int visit) {
        return EXCEPTION.days.contains(String.valueOf(visit));
    }
}
