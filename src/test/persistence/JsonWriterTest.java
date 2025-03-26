package persistence;

import model.Expense;
import model.Income;
import model.BudgetManager;
import model.BudgetSummary;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            BudgetManager budgetManager = new BudgetManager(1000);
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("Expected IOException");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyBudgetManager() {
        try {
            BudgetManager budgetManager = new BudgetManager(1000);
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyBudgetManager.json");
            writer.open();
            writer.write(budgetManager);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyBudgetManager.json");
            budgetManager = reader.read();

            assertEquals(1000, budgetManager.getSpendingLimit());
            assertEquals(0, budgetManager.getExpenses().size());
            assertEquals(0, budgetManager.getIncomes().size());
            assertEquals(0, budgetManager.getCategories().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }


    @SuppressWarnings("methodlength")
    @Test
    void testWriterGeneralBudgetManager() {
        try {
            BudgetManager budgetManager = new BudgetManager(1000);
            budgetManager.addExpense(new Expense("Bread", "Food", 5));
            budgetManager.addExpense(new Expense("Movie", "Entertainment", 10));
            budgetManager.addIncome(new Income("Salary", "Work", 1000));
            budgetManager.addIncome(new Income("Bonus", "Work", 200));
            budgetManager.addCategory("Rent");

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralBudgetManager.json");
            writer.open();
            writer.write(budgetManager);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralBudgetManager.json");
            budgetManager = reader.read();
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
            fail("Exception should not have been thrown");
        }
    }

}

// Source: JsonSerializationDemo