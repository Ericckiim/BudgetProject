package persistence;

import model.BudgetManager;
import model.BudgetSummary;
import model.Expense;
import model.Income;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noFile.json");
        try {
            BudgetManager budgetManager = reader.read();
            fail("Expected IOException");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyBudgetManager() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyBudgetManager.json");
        try {
            BudgetManager budgetManager = reader.read();

            assertEquals(1000, budgetManager.getSpendingLimit());
            assertEquals(0, budgetManager.getExpenses().size());
            assertEquals(0, budgetManager.getIncomes().size());
            assertEquals(0, budgetManager.getCategories().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralBudgetManager() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralBudgetManager.json");
        try {
            BudgetManager budgetManager = reader.read();
            BudgetSummary budgetSummary = new BudgetSummary(budgetManager);
            budgetSummary.calculateRemainingBudget();

            assertEquals(1000, budgetManager.getSpendingLimit());

            assertEquals(2, budgetManager.getExpenses().size());
            checkExpense("Bread", "Food", 5, budgetManager.getExpenses().get(0));
            checkExpense("Movie", "Entertainment", 10, budgetManager.getExpenses().get(1));

            assertEquals(2, budgetManager.getIncomes().size());
            checkIncome("Salary", "Work", 1000, budgetManager.getIncomes().get(0));
            checkIncome("Bonus", "Work", 200, budgetManager.getIncomes().get(1));

            assertEquals(4, budgetManager.getCategories().size());
            assertEquals("Food", budgetManager.getCategories().get(0));
            assertEquals("Entertainment", budgetManager.getCategories().get(1));
            assertEquals("Work", budgetManager.getCategories().get(2));
            assertEquals("Rent", budgetManager.getCategories().get(3));

            assertEquals(15, budgetSummary.getTotalExpenses());
            assertEquals(1200, budgetSummary.getTotalIncomes());
            assertEquals(2185, budgetSummary.getRemainingBudget());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}

// Source: JsonSerializationDemo
