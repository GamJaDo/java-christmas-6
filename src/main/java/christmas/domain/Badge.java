package christmas.domain;

public class Badge {

    private int star;
    private int tree;
    private int santa;

    public Badge(int star, int tree, int santa) {
        this.star = star;
        this.tree = tree;
        this.santa = santa;
    }

    public int getStar() {
        return star;
    }

    public int getTree() {
        return tree;
    }

    public int getSanta() {
        return santa;
    }

    public boolean totalBadge() {
        return star + tree + santa > 0;
    }

    public boolean distinctionStar(int benefitTotalAmount) {
        return benefitTotalAmount > 5000;
    }

    public boolean distinctionTree(int benefitTotalAmount) {
        return benefitTotalAmount > 10000;
    }

    public boolean distinctionSanta(int benefitTotalAmount) {
        return benefitTotalAmount > 20000;
    }

    public void currentStar() {
        this.star += 1;
    }

    public void currentTree() {
        this.tree += 1;
    }

    public void currentSanta() {
        this.santa += 1;
    }
}
