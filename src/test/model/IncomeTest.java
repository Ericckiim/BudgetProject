package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IncomeTest {
    private Income testIncome;

    @BeforeEach
    void runBefore() {
        testIncome = new Income("Bonus", "Work", 500);
    }

    @Test
    void testConstructor() {
        assertEquals("Bonus", testIncome.getName());
        assertEquals("Work", testIncome.getCategory());
        assertEquals(500, testIncome.getAmt());
    }

    @Test
    void testIncreaseAmtBy() {
        testIncome.increaseAmtBy(100);
        assertEquals(600, testIncome.getAmt());
    }

    @Test
    void testDecreaseAmtBy() {
        testIncome.decreaseAmtBy(200);
        assertEquals(300, testIncome.getAmt());
    }

}
