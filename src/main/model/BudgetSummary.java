package model;


//  Represents a BudgetSummary with totalExpenses,
//  totalIncome, remainingBudget, categoryTotalExpenses,
//  categoryTotalIncome and categoryTotal
public class BudgetSummary {


    //  FFECTS: creates a BudgetSummary with the budgetManager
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
    
    public double getCategoryTotalExpenses() {
        return 0; //stub
    } 

    public double getCategoryTotalIncomes() {
        return 0; //stub
    } 

    public double getCategoryTotal() {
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

    //  REQUIRES: category exists in list of categories
    //  MODIFIES: this
    //  EFFECTS: calculates total expenses for given category
    public void categoryTotalExpenses(String category) {
        //stub
    }

    //  REQUIRES: category exists in list of categories
    //  MODIFIES: this
    //  EFFECTS: calculates total incomes for given category
    public void categoryTotalIncomes(String category) {
        //stub
    }

    //  REQUIRES: category exists in list of categories
    //  MODIFIES: this
    //  EFFECTS: calculates total for given category by taking
    //           categoryTotalIncome - categoryTotalExpenses
    public void categoryTotal(String category) {
        //stub
    }
}
