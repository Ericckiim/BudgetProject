package persistence;

import model.Expense;
import model.Income;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {

    protected void checkExpense(String name, String category, double amt, Expense expense) {
        assertEquals(name, expense.getName());
        assertEquals(category, expense.getCategory());
        assertEquals(amt, expense.getAmt());
    }

    protected void checkIncome(String name, String category, double amt, Income income) {
        assertEquals(name, income.getName());
        assertEquals(category, income.getCategory());
        assertEquals(amt, income.getAmt());
    }
}

// Source: JsonSerializationDemo