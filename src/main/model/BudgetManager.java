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
    //  EFFECTS: adds expense to list of expenses
    public void addExpense(Expense expense) {
        //stub 
    }

    //  MODIFIES: this
    //  EFFECTS: adds income to list of incomes
    public void addIncome(Income income) {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: adds category to list of categories
    public void addCategory(String category) {
        //stub
    }

    //  REQUIRES: newLimit >= 0
    //  MODIFIES: this, budgetManager
    //  EFFECTS: updates spendingLimit to newLimit and updates
    //           remainingBudget to reflect newLimit
    public void editSpendingLimit(double newLimit) {
        //stub
    }

    //  REQUIRES: currentName to exist in list of Expenses, newAmount > 0
    //  MODIFIES: this, budgetSummary
    //  EFFECTS: edits an existing expense with currentName to newName,
    //           category to newCategory and amt to newAmount, and updates
    //           totalExpenses in budgetSummary
    public void editExpense(String currentName, String newName, String newCategory, double newAmount) {
        //stub
    }

    //  REQUIRES: currentName to exist in list of Incomes, newAmount > 0
    //  MODIFIES: this
    //  EFFECTS: edits an existing income with currentName to newName,
    //           category to newCategory and amt to newAmount and updates
    //           totalIncomes in budgetSummary
    public void editIncome(String currentName, String newName, String newCategory, double newAmount) {
        //stub
    }

    //  REQUIRES: currentName to exist in list of Categories
    //  MODIES: this
    //  EFFECTS: updates categories currentName to newName
    public void editCategory(String currentName, String newName) {
        //stub 
    }
}
