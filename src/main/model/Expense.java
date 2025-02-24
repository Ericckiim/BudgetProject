package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents an expense with a name, category and the amount
public class Expense implements Writable {
    private String name;
    private String category;
    private double amt;

    
    //  REQUIRES: amt > 0
    //  EFFECTS: creates a new Expense with the name of the expense
    //           category of the expense, and the amount
    public Expense(String name, String category, double amt) {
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
    //  EFFECTS: increases the amt for the expense by increase 
    public void increaseAmtBy(double increase) {
        amt += increase;
    }

    //  REQUIRES: decrease < amt
    //  MODIFIES: this
    //  EFFECTS: decreases the amt for the expense by decrease
    public void decreaseAmtBy(double decrease) {
        amt -= decrease;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("category", category);
        json.put("amt", amt);
        return json;
    }
}

// Source: JsonSerializationDemo
