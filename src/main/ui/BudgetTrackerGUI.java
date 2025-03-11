package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;

import model.BudgetManager;
import model.BudgetSummary;
import persistence.JsonReader;
import persistence.JsonWriter;

    // Represents a BudgetTrackerGUI that displays the GUI for BudgetTracker app
public class BudgetTrackerGUI extends JFrame {
    private static final String JSON_STORE = "./data/budgetmanager.json";
    private BudgetManager manager;
    private BudgetSummary summary;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JTextArea displayArea;
    private JButton addExpenseButton, addIncomeButton, saveButton, loadButton;

    //  EFFECTS: Runs the GUI
    public BudgetTrackerGUI() {
        
    }

    //  MODIFIES: this
    //  EFFECTS: sets up the main UI components
    private void setup() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: asks user to load previous file on startup
    private void displayLoadPrompt() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: asks user to enter new spending limit
    private void enterNewBudget() {
        //stub
    }

    //  EFFECTS: displays budget summary
    private void displaySummary() {
        //stub
    }

    //  EFFECTS: displays all expenses
    private void displayExpenses() {
        //stub
    }   

    //  EFFECTS: displays all incomes
    private void displayIncomes() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: adds an expense to list of expenses
    private void addExpense() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: adds an income to list of incomes
    private void addIncome() {
        //stub
    }

    //  EFFECTS: saves BudgetManager to file
    private void saveBudgetManager() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: loads BudgetManager from file
    private void loadBudgetManager() {
        //stub
    }   

    //  EFFECTS: runs application
    public static void main(String[] args) {
        //stub
    }
}
