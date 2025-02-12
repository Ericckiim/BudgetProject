package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BudgetManagerTest {
    private BudgetManager testBudgetManager;
    private Expense testExpense;
    private Income testIncome;
    
    @BeforeEach
    void runBefore() {
        testBudgetManager = new BudgetManager(1000);
        testExpense = new Expense("Bread", "Food", 5);
        testIncome = new Income("Wage", "Work", 100);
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
        testBudgetManager.addExpense(testExpense);
        ArrayList<Expense> expectedExpense = new ArrayList<Expense>();
        expectedExpense.add(testExpense);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Food");

        assertEquals(1, testBudgetManager.getExpenses().size());
        assertEquals(expectedExpense, testBudgetManager.getExpenses());

        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddIncomeCategoryNotIn() {
        testBudgetManager.addIncome(testIncome);
        ArrayList<Income> expectedIncome = new ArrayList<Income>();
        expectedIncome.add(testIncome);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Work");

        assertEquals(1, testBudgetManager.getIncomes().size());
        assertEquals(expectedIncome, testBudgetManager.getIncomes());
        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddExpenseCategoryIn() {
        testBudgetManager.addExpense(testExpense);
        testBudgetManager.addCategory("Food");
        ArrayList<Expense> expectedExpense = new ArrayList<Expense>();
        expectedExpense.add(testExpense);
        ArrayList<String> expectedCategories = new ArrayList<String>();
        expectedCategories.add("Food");

        assertEquals(1, testBudgetManager.getExpenses().size());
        assertEquals(expectedExpense, testBudgetManager.getExpenses());

        assertEquals(1, testBudgetManager.getCategories().size());
        assertEquals(expectedCategories, testBudgetManager.getCategories());
    }

    @Test
    void testaddIncomeCategoryIn() {
        testBudgetManager.addIncome(testIncome);
        testBudgetManager.addCategory("Work");
        ArrayList<Income> expectedIncome = new ArrayList<Income>();
        expectedIncome.add(testIncome);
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
    void testviewExpensesEmpty() {
        assertTrue(testBudgetManager.viewExpenses().isEmpty());
    }

    @Test
    void testviewExpenses() {
        testBudgetManager.addExpense(testExpense);
        ArrayList<Expense> expectedExpenses = new ArrayList<Expense>();
        expectedExpenses.add(testExpense);

        assertEquals(expectedExpenses, testBudgetManager.viewExpenses());
    }

    @Test
    void testviewIncomesEmpty() {
        assertTrue(testBudgetManager.viewIncomes().isEmpty());
    }

    @Test
    void testviewIncomes() {
        testBudgetManager.addIncome(testIncome);
        ArrayList<Income> expectedIncomes = new ArrayList<Income>();
        expectedIncomes.add(testIncome);

        assertEquals(expectedIncomes, testBudgetManager.viewIncomes());
    }

    @Test
    void testviewCategoriesEmpty() {
        assertTrue(testBudgetManager.viewCategories().isEmpty());
        assertEquals(0, testBudgetManager.viewCategories().size());
    }

    @Test
    void testviewCategories() {
        testBudgetManager.addCategory("Food");
        testBudgetManager.addCategory("Rent");
        ArrayList<String> expectedCategories = new ArrayList<String>();

        expectedCategories.add("Food");
        expectedCategories.add("Rent");

        assertEquals(expectedCategories, testBudgetManager.viewCategories());
        assertEquals(2, testBudgetManager.viewCategories().size());
    }
}
