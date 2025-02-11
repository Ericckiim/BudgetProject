package model;

import java.util.ArrayList;

// Represents a BudgetManager with a monthly spending limit, 
// list of income transactions, list of expense transactions
//  and a list of categories
public class BudgetManager {


    // REQUIRES: limit >= 0
    // EFFECTS: creates a BudgetManager with the monthly spending
    //          limit being set to limit, an empty list of expenses,
    //          empty list of income and empty list of categories
    public BudgetManager(double limit) {
        // stub
    }

    public double getSpendingLimit() {
        return 0; //stub
    }

    public ArrayList<Expense> getExpenses() {
        return null; //stub
    }

    public ArrayList<Income> getIncomes() {
        return null; //stub
    }

    public ArrayList<String> getCategories() {
        return null; //stub
    }   

    //  MODIFIES: this
    //  EFFECTS: adds expense to list of expenses, and adds the
    //           category of the expense to list of categories
    //           if not in the list of categories
    public void addExpense(Expense expense) {
        //stub 
    }

    //  MODIFIES: this
    //  EFFECTS: adds income to list of incomes, and adds the 
    //           category of the income to list of categories
    //           if not in the list of categories
    public void addIncome(Income income) {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: adds category to list of categories if category
    //           is not in the list of categories
    public void addCategory(String category) {
        //stub
    }

    //  EFFECTS: returns the current list of expenses, if there are
    //           no expenses, returns empty list
    public ArrayList<Expense> viewExpenses() {
        return null; //stub
    }

    //  EFFECTS: returns the current list of incomes, if there are
    //           no incomes, returns empty list
    public ArrayList<Income> viewIncomes() {
        return null; //stub
    }

    //  EFFECTS: returns the current list of categories, if there are
    //           no categories, returns empty list
    public ArrayList<String> viewCategories() {
        return null; //stub
    }
}
