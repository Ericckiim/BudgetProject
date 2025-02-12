package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpenseTest {
    private Expense testExpense;

    @BeforeEach
    void runBefore() {
        testExpense = new Expense("Bread", "Food", 5);
    }

    @Test
    void testConstructor() {
        assertEquals("Bread", testExpense.getName());
        assertEquals("Food", testExpense.getCategory());
        assertEquals(5, testExpense.getAmt());
    }

    @Test
    void testIncreaseAmtBy() {
        testExpense.increaseAmtBy(10);
        assertEquals(15, testExpense.getAmt());
    }

    @Test
    void testDecreaseAmtBy() {
        testExpense. decreaseAmtBy(3);
        assertEquals(2, testExpense.getAmt());
    }
}
