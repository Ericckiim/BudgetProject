package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BudgetSummaryTest {
    private BudgetSummary testBudgetSummary;
    private BudgetManager testBudgetManager;
    private Expense expense1;
    private Expense expense2;
    private Income income1;
    private Income income2;



    @BeforeEach
    void runBefore() {
        testBudgetManager = new BudgetManager(1000);
        testBudgetSummary = new BudgetSummary(testBudgetManager);
        expense1 = new Expense("Bread", "Food", 5);
        expense2 = new Expense("Eggs", "Food", 7);
        income1 = new Income("Wage", "Work", 1000);
        income2 = new Income("Bonus", "Work", 500);
    }

    @Test
    void testConstructor() {
        assertEquals(0, testBudgetSummary.getTotalExpenses());
        assertEquals(0, testBudgetSummary.getTotalIncomes());
        assertEquals(1000, testBudgetSummary.getRemainingBudget());
    }

    @Test
    void testTotalExpensesSingle() {
        testBudgetManager.addExpense(expense1);

        testBudgetSummary.totalExpenses();
        assertEquals(5, testBudgetSummary.getTotalExpenses());
    }

    @Test
    void testTotalExpensesMultiple() {
        testBudgetManager.addExpense(expense1);
        testBudgetManager.addExpense(expense2);

        testBudgetSummary.totalExpenses();
        assertEquals(12, testBudgetSummary.getTotalExpenses());
    }

    @Test
    void testTotalIncomesSingle() {
        testBudgetManager.addIncome(income1);

        testBudgetSummary.totalIncomes();
        assertEquals(1000, testBudgetSummary.getTotalIncomes());
    }

    @Test
    void testTotalIncomesMultiple() {
        testBudgetManager.addIncome(income1);
        testBudgetManager.addIncome(income2);

        testBudgetSummary.totalIncomes();
        assertEquals(1500, testBudgetSummary.getTotalIncomes());
    }

    @Test
    void testCalculateRemainingBudgetExpenses() {
        testBudgetManager.addExpense(expense1);
        testBudgetManager.addExpense(expense2);

        testBudgetSummary.calculateRemainingBudget();
        assertEquals(988, testBudgetSummary.getRemainingBudget());
    }

    @Test
    void testCalculateRemainingBudgetIncomes() {
        testBudgetManager.addIncome(income1);
        testBudgetManager.addIncome(income1);

        testBudgetSummary.calculateRemainingBudget();
        assertEquals(2500, testBudgetSummary.getRemainingBudget());
    }

    @Test
    void testCalculateRemainingBudget() {
        testBudgetManager.addExpense(expense1);
        testBudgetManager.addExpense(expense2);
        testBudgetManager.addIncome(income1);
        testBudgetManager.addIncome(income1);

        testBudgetSummary.calculateRemainingBudget();
        assertEquals(2488, testBudgetSummary.getRemainingBudget());
    }
}
