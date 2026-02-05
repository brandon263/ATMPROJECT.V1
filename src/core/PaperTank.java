package core;

public class PaperTank {
    private int currentSheets;

    public PaperTank(int sheets) {
        this.currentSheets = sheets;
    }

    public boolean hasPaper() { return currentSheets > 0; }

    public void useSheet() {
        if (hasPaper()) currentSheets--;
    }

    public int getCurrentSheets() { return currentSheets; }
    public void refill(int amount) { this.currentSheets += amount; }
}