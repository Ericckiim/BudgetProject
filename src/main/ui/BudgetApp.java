package ui;

import model.BudgetManager;
import model.BudgetSummary;
import model.Expense;
import model.Income;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

//  Budget Tracker App
public class BudgetApp {
    private BudgetManager manager;
    private BudgetSummary summary;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/budgetmanager.json";

    //  EFFECTS: runs the budget application
    public BudgetApp() throws FileNotFoundException {
        runBudget();
    }

    //  MODIFIES: this
    //  EFFECTS: handles input from user until user quits
    private void runBudget() {
        boolean keepRunning = true;
        init();

        while (keepRunning) {
            displayMenu();
            String command = input.next();

            if (command.equals("q")) {
                keepRunning = false;
            } else {
                processCommand(command);
            }
        }
        System.out.println("Closing the application!");
    }

    //  MODIFIES: this
    //  EFFECTS: processes user commandws
    private void processCommand(String command) {
        if (command.equals("e")) {
            addExpense();
        } else if (command.equals("i")) {
            addIncome();
        } else if (command.equals("c")) {
            addCategory();
        } else if (command.equals("v")) {
            viewList();
        } else if (command.equals("b")) {
            printSummary();
        } else if (command.equals("s")) {
            saveBudgetManager();
        } else {
            System.out.println("Not a valid selection.");
        }
    }

    //  MODIFIES: this
    //  EFFECTS: initializes the BudgetManager and BudgetSummary
    private void init() {
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        System.out.println("Welcome to BudgetTracker!");
        System.out.println("1 -> New BudgetManager");
        System.out.println("2 -> Load from File");

        String choice = input.next();
        if (choice.equals("1")) {
            newBudget();
        } else if (choice.equals("2")) {
            loadBudgetManager();
        } else {
            System.out.println("Invalid choice");
            init();
        }
    }

    //  MODIFIES: this
    //  EFFECTS: asks user for spending limit and creates new BudgetManager with limit
    private void newBudget() {
        System.out.println("Enter monthly spending limit: ");
        double limit = input.nextDouble();
        manager = new BudgetManager(limit);
        summary = new BudgetSummary(manager);
    }

    //  EFFECTS: displays menu
    private void displayMenu() {
        System.out.println("Select from the following: ");
        System.out.println("e -> Add an expense");
        System.out.println("i -> Add an income");
        System.out.println("c -> Add a category");
        System.out.println("v -> View expenses,incomes, or categories");
        System.out.println("b -> View budget summary");
        System.out.println("s -> Save to File");
        System.out.println("q -> Quit!");
    }

    //  MODIFES: this
    //  EFFECTS: gets info from user about expense and adds it
    private void addExpense() {
        System.out.println("Enter name: ");
        String name = input.next();
        System.out.println("Enter category: ");
        String category = input.next();
        System.out.println("Enter amount: ");
        Double amt = input.nextDouble();

        Expense expense = new Expense(name, category, amt);
        manager.addExpense(expense);
    }

    //  MODIFIES: this
    //  EFFECTS: gets info from user about income and adds it
    private void addIncome() {
        System.out.println("Enter name: ");
        String name = input.next();
        System.out.println("Enter category: ");
        String category = input.next();
        System.out.println("Enter amount: ");
        Double amt = input.nextDouble();

        Income income = new Income(name, category, amt);
        manager.addIncome(income);
    }

    //  MODIFES: this
    //  EFFECTS: gets info from user about category and adds it
    private void addCategory() {
        System.out.println("Enter category name: ");
        String category = input.next();

        manager.addCategory(category);
    }


    //  EFFECTS: prints out Summary of Budget
    private void printSummary() {
        summary.calculateRemainingBudget();
        System.out.println("Total Expenses: " + summary.getTotalExpenses());
        System.out.println("Total Incomes: " + summary.getTotalIncomes());
        System.out.println("Remaining Budget: " + summary.getRemainingBudget());
    }

    //  EFFECTS: user selects a list to view, either expenses, incomes or categories
    private void viewList() {
        System.out.println("Select a list to view: ");
        System.out.println("e -> expenses");
        System.out.println("i -> incomes");
        System.out.println("c -> categories");
        String choice = input.next();

        if (choice.equals("e")) {
            viewExpenses();
        } else if (choice.equals("i")) {
            viewIncomes();
        } else if (choice.equals("c")) {
            viewCategories();
        } else {
            System.out.println("Invalid selection");
        }

    }

    //  EFFECTS: displays list of all expenses
    private void viewExpenses() {
        ArrayList<Expense> expenses = manager.getExpenses();

        if (expenses.isEmpty()) {
            System.out.println("No expenses!");
        } else {
            System.out.println("Expenses: ");
            for (Expense e : expenses) {
                System.out.println("Name: " + e.getName() + " | Category: " + e.getCategory() + " | Amount: " + e.getAmt());
            }
        }
    }

    //  EFFECTS: displays list of all incomes
    private void viewIncomes() {
        ArrayList<Income> incomes = manager.getIncomes();

        if (incomes.isEmpty()) {
            System.out.println("No incomes!");
        } else {
            System.out.println("Incomes: ");
            for (Income i : incomes) {
                System.out.println("Name: " + i.getName() + " | Category: " + i.getCategory() + " | Amount: " + i.getAmt());
            }
        }
    }

    //  EFFECTS: displays list of all categories
    private void viewCategories() {
        ArrayList<String> categories = manager.getCategories();

        if (categories.isEmpty()) {
            System.out.println("No categories!");
        } else {
            System.out.println("Categories: ");
            for (String s : categories) {
                System.out.println(s);
            }
        }
    }

    private void saveBudgetManager() {
        try {
            jsonWriter.open();
            jsonWriter.write(manager);
            jsonWriter.close();
            System.out.println("Successfully saved to " + JSON_STORE + " !");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to save to file :(");
        }
    }

    private void loadBudgetManager() {
        try {
            manager = jsonReader.read();
            summary = new BudgetSummary(manager);
            summary.calculateRemainingBudget();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read file");
            init();
        }
    }

}
