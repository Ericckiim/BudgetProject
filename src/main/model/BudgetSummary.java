package model;


//  Represents a BudgetSummary with totalExpenses,
//  totalIncome, remainingBudget
public class BudgetSummary {


    //  EFFECTS: creates a BudgetSummary with the budgetManager
    //           with totalExpenses, totalIncome and remainingBudget
    public BudgetSummary(BudgetManager budgetManager) {
        //stub 
    }

    public double getTotalExpenses() {
        return 0; //stub
    } 

    public double getTotalIncomes() {
        return 0; //stub
    } 

    public double getRemainingBudget() {
        return 0; //stub
    } 

    //  MODIFIES: this
    //  EFFECTS: calculates total expenses from all expenses
    public void totalExpenses() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: calculates total incomes from all incomes
    public void totalIncomes() {
        //stub
    }

    //  MODIFIES: this, budgetManager
    //  EFFECTS: calculates the remaining budget by adding totalIncomes
    //           and subtracting totalExpenses from monthlySpendingLimit
    //           Also updates spendingLimit in budgetManager
    public void calculateRemainingBudget() {
         //stub
    }
    
}
