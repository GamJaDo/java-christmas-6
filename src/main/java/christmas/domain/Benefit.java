package christmas.domain;

public class Benefit {

    private int christmasDiscount;
    private int weekDaysDiscount;
    private int freeDaysDiscount;
    private int exceptionDiscount;
    private int giveawayEvent;

    private int benefitTotalAmount;

    public Benefit(int christmasDiscount, int weekDaysDiscount, int freeDaysDiscount, int exceptionDiscount,
        int giveawayEvent) {
        this.christmasDiscount = christmasDiscount;
        this.weekDaysDiscount = weekDaysDiscount;
        this.freeDaysDiscount = freeDaysDiscount;
        this.exceptionDiscount = exceptionDiscount;
        this.giveawayEvent = giveawayEvent;
    }

    public int getChristmasDiscount() {
        return christmasDiscount;
    }

    public int getWeekDaysDiscount() {
        return weekDaysDiscount;
    }

    public int getFreeDaysDiscount() {
        return freeDaysDiscount;
    }

    public int getExceptionDiscount() {
        return exceptionDiscount;
    }

    public int getGiveawayEvent() {
        return giveawayEvent;
    }

    public int getBenefitTotalAmount() {
        return benefitTotalAmount;
    }

    public int getBenefitTotalAmountWithoutGiveaway() {
        return benefitTotalAmount - giveawayEvent;
    }

    public void calculateChristmasDiscount(int visit) {
        this.christmasDiscount = (visit - 1) * 100 + 1000;
    }

    public void calculateWeekDaysDiscount(int dessertCount) {
        this.weekDaysDiscount = dessertCount * 2023;
    }

    public void calculateFreeDaysDiscount(int dessertCount) {
        this.freeDaysDiscount = dessertCount * 2023;
    }

    public void setGiveawayEvent() {
        this.giveawayEvent = 25000;
    }

    public void setExceptionDiscount() {
        this.exceptionDiscount = 1000;
    }

    public void calculateBenefitTotalAmount() {
        this.benefitTotalAmount = this.christmasDiscount + this.weekDaysDiscount + this.freeDaysDiscount
            + this.exceptionDiscount + this.giveawayEvent;
    }
}
