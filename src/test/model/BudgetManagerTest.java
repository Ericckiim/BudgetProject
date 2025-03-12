package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BudgetManagerTest {
    private BudgetManager testBudgetManager;
    private Expense testExpense1;
    private Expense testExpense2;
    private Income testIncome1;
    private Income testIncome2;
    
    @BeforeEach
    void runBefore() {
        testBudgetManager = new BudgetManager(1000);
        testExpense1 = new Expense("Bread", "Food", 5);
        testExpense2 = new Expense("Shirt", "Clothes", 40);
        testIncome1 = new Income("Wage", "Work", 100);
        testIncome2 = new Income("Bonus", "Work", 50);
    }

    @Test
    void testConstructor() {
        assertEquals(1000, testBudgetManager.getSpendingLimit());

        assertTrue(testBudgetManager.getExpenses().isEmpty());
        assertEquals(0, testBudgetManager.getExpenses().size());
        assertTrue(testBudgetManager.getIncomes().isEmpty());
        assertEquals(0, testBudgetManager.getIncomes().size());
        assertTrue(testBudgetManager.getCategories().isEmpty());
        assertEquals(0, testBudgetManager.getCategories().size());
    }

    @Test
    void testaddExpenseCategoryNotIn() {
        testBudgetManager.addExpense(testExpense1);
        ArrayList<Expense> expectedExpense = new ArrayList<Expense>();
        expectedExpense.add(testExpense1);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Food");

        assertEquals(1, testBudgetManager.getExpenses().size());
        assertEquals(expectedExpense, testBudgetManager.getExpenses());

        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddIncomeCategoryNotIn() {
        testBudgetManager.addIncome(testIncome1);
        ArrayList<Income> expectedIncome = new ArrayList<Income>();
        expectedIncome.add(testIncome1);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Work");

        assertEquals(1, testBudgetManager.getIncomes().size());
        assertEquals(expectedIncome, testBudgetManager.getIncomes());
        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddExpenseCategoryIn() {
        testBudgetManager.addExpense(testExpense1);
        testBudgetManager.addCategory("Food");
        ArrayList<Expense> expectedExpense = new ArrayList<Expense>();
        expectedExpense.add(testExpense1);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Food");

        assertEquals(1, testBudgetManager.getExpenses().size());
        assertEquals(expectedExpense, testBudgetManager.getExpenses());

        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddIncomeCategoryIn() {
        testBudgetManager.addIncome(testIncome1);
        testBudgetManager.addCategory("Work");
        ArrayList<Income> expectedIncome = new ArrayList<Income>();
        expectedIncome.add(testIncome1);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Work");

        assertEquals(1, testBudgetManager.getIncomes().size());
        assertEquals(expectedIncome, testBudgetManager.getIncomes());
        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddCategoryNotIn() {
        testBudgetManager.addCategory("Rent");
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Rent");

        assertEquals(expectedCategories, testBudgetManager.getCategories());
        assertEquals(1, testBudgetManager.getCategories().size());
    }

    @Test
    void testaddCategoryAlreadyIn() {
        testBudgetManager.addCategory("Rent");
        testBudgetManager.addCategory("Rent");
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Rent");

        assertEquals(expectedCategories, testBudgetManager.getCategories());
        assertEquals(1, testBudgetManager.getCategories().size());
    }

    @Test
    void testaddCategoryMultiple() {
        testBudgetManager.addCategory("Rent");
        testBudgetManager.addCategory("Food");
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Rent");
        expectedCategories.add("Food");

        assertEquals(expectedCategories, testBudgetManager.getCategories());
        assertEquals(2, testBudgetManager.getCategories().size());
    }

    @Test
    void testRemoveExpenseSingleExpense() {
        testBudgetManager.addExpense(testExpense1);
        testBudgetManager.removeExpense(testExpense1);

        assertTrue(testBudgetManager.getExpenses().isEmpty());
        assertEquals(0, testBudgetManager.getExpenses().size());
    }

    @Test
    void testRemoveExpenseMultipleExpenses() {
        testBudgetManager.addExpense(testExpense1);
        testBudgetManager.addExpense(testExpense2);
        testBudgetManager.removeExpense(testExpense1);

        assertEquals(1, testBudgetManager.getExpenses().size());
        assertTrue(testBudgetManager.getExpenses().contains(testExpense2));
        assertEquals(testExpense2, testBudgetManager.getExpenses().get(0));
    }

    @Test
    void testRemoveIncomeSingleIncome() {
        testBudgetManager.addIncome(testIncome1);
        testBudgetManager.removeIncome(testIncome1);

        assertTrue(testBudgetManager.getIncomes().isEmpty());
        assertEquals(0, testBudgetManager.getIncomes().size());
    }

    @Test
    void testRemoveIncomeMultipleIncome() {
        testBudgetManager.addIncome(testIncome1);
        testBudgetManager.addIncome(testIncome2);
        testBudgetManager.removeIncome(testIncome1);

        assertEquals(1, testBudgetManager.getIncomes().size());
        assertTrue(testBudgetManager.getIncomes().contains(testIncome2));
        assertEquals(testIncome2, testBudgetManager.getIncomes().get(0));
    }

}
