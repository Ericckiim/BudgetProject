package model;

//  Represents an Income with a name, category and an amt
public class Income {
    private String name;
    private String category;
    private double amt;

    //  REQUIRES: amt > 0
    //  EFFECTS: creates a new Income with the name of the income
    //           category of the income, and the amount
    public Income(String name, String category, double amt) {
        this.name = name;
        this.category = category;
        this.amt = amt;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getAmt() {
        return amt; 
    }

    //  MODIFIES: this
    //  EFFECTS: increases the amt for the income by increase 
    public void increaseAmtBy(double increase) {
        amt += increase;
    }

    //  REQUIRES: decrease < amt
    //  MODIFIES: this
    //  EFFECTS: decreases the amt for the income by decrease
    public void decreaseAmtBy(double decrease) {
        amt -= decrease;
    }
}
