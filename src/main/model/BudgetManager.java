package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a BudgetManager with a monthly spending limit, 
// list of income transactions, list of expense transactions
//  and a list of categories
public class BudgetManager implements Writable {
    private double limit;
    private ArrayList<Expense> expenses;
    private ArrayList<Income> incomes;
    private ArrayList<String> categories;


    // REQUIRES: limit >= 0
    // EFFECTS: creates a BudgetManager with the monthly spending
    //          limit being set to limit, an empty list of expenses,
    //          empty list of income and empty list of categories
    public BudgetManager(double limit) {
        this.limit = limit;
        expenses = new ArrayList<Expense>();
        incomes = new ArrayList<Income>();
        categories = new ArrayList<String>();
    }

    public double getSpendingLimit() {
        return limit;
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public ArrayList<Income> getIncomes() {
        return incomes;
    }

    public ArrayList<String> getCategories() {
        return categories;
    }   

    //  MODIFIES: this
    //  EFFECTS: adds expense to list of expenses, and adds the
    //           category of the expense to list of categories
    //           if not in the list of categories
    public void addExpense(Expense expense) {
        if (!categories.contains(expense.getCategory())) {
            categories.add(expense.getCategory());
        }
        expenses.add(expense);

        EventLog.getInstance().logEvent(new Event("Added Expense: " + expense.getName()));
    }

    //  MODIFIES: this
    //  EFFECTS: adds income to list of incomes, and adds the 
    //           category of the income to list of categories
    //           if not in the list of categories
    public void addIncome(Income income) {
        if (!categories.contains(income.getCategory())) {
            categories.add(income.getCategory());
        }
        incomes.add(income);
        EventLog.getInstance().logEvent(new Event("Added Income: " + income.getName()));
    }

    //  MODIFIES: this
    //  EFFECTS: removes expense from list of expenses
    public void removeExpense(Expense expense) {
        expenses.remove(expense);
        EventLog.getInstance().logEvent(new Event("Removed Expense: " + expense.getName()));
    }

    //  MODIFIES: this
    //  EFFECTS: removes income from list of incomes
    public void removeIncome(Income income) {
        incomes.remove(income);
        EventLog.getInstance().logEvent(new Event("Removed Income: " + income.getName()));
    }

    //  MODIFIES: this
    //  EFFECTS: adds category to list of categories if category
    //           is not in the list of categories
    public void addCategory(String category) {
        if (!categories.contains(category)) {
            categories.add(category);
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("limit", limit);
        json.put("expenses", expensesToJson());
        json.put("incomes", incomesToJson());
        json.put("categories", new JSONArray(categories));
        return json;
    }

    public JSONArray expensesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Expense e : expenses) {
            jsonArray.put(e.toJson());
        }
        return jsonArray;
    }

    public JSONArray incomesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Income i : incomes) {
            jsonArray.put(i.toJson());
        }   
        return jsonArray;
    }

}

// Source: JsonSerializationDemo