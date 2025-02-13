package model;

import java.util.ArrayList;

//  Represents a BudgetSummary with totalExpenses,
//  totalIncome, remainingBudget
public class BudgetSummary {
    private double totalExpenses;
    private double totalIncomes;
    private double remainingBudget;
    private BudgetManager budgetManager;
    

    //  EFFECTS: creates a BudgetSummary with the budgetManager
    //           with totalExpenses, totalIncome and remainingBudget
    public BudgetSummary(BudgetManager budgetManager) {
        this.budgetManager = budgetManager;
        this.totalExpenses = 0;
        this.totalIncomes = 0;
        this.remainingBudget = budgetManager.getSpendingLimit();
    }

    public double getTotalExpenses() {
        return totalExpenses;
    } 

    public double getTotalIncomes() {
        return totalIncomes;
    } 

    public double getRemainingBudget() {
        return remainingBudget;
    } 

    //  MODIFIES: this
    //  EFFECTS: calculates total expenses from all expenses
    public void totalExpenses() {
        ArrayList<Expense> expenses = budgetManager.getExpenses();
        for (Expense e : expenses) {
            totalExpenses += e.getAmt();
        }
    }

    //  MODIFIES: this
    //  EFFECTS: calculates total incomes from all incomes
    public void totalIncomes() {
        ArrayList<Income> incomes = budgetManager.getIncomes();
        for (Income i : incomes) {
            totalIncomes += i.getAmt();
        }
    }

    //  MODIFIES: this
    //  EFFECTS: calculates the remaining budget by adding totalIncomes
    //           and subtracting totalExpenses from monthlySpendingLimit
    public void calculateRemainingBudget() {
        totalExpenses = 0;
        totalIncomes = 0;
        totalExpenses();
        totalIncomes();

        remainingBudget = budgetManager.getSpendingLimit() + getTotalIncomes() - getTotalExpenses();
    }
    
}
