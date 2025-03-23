package ui;

import java.awt.BorderLayout;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.Event;
import model.EventLog;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;

import model.BudgetManager;
import model.BudgetSummary;
import model.Expense;
import model.Income;
import persistence.JsonReader;
import persistence.JsonWriter;

    // Represents a BudgetTrackerGUI that displays the GUI for BudgetTracker app
public class BudgetTrackerGUI extends JFrame {
    private static final String JSON_STORE = "./data/budgetmanager.json";
    private BudgetManager manager;
    private BudgetSummary summary;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    //  EFFECTS: Runs the GUI
    public BudgetTrackerGUI() {
        super("Budget Tracker");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(800, 600);
        
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        setup();
        displayLoadPrompt();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog(EventLog.getInstance());
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    //  EFFECTS: prints out all the logs to the console
    private void printEventLog(EventLog eventLog) {
        System.out.println("Event log for current session: ");
        for (Event e : eventLog) {
            System.out.println(e.toString());
        }
    }

    //  MODIFIES: this
    //  EFFECTS: sets up the main UI components
    private void setup() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        ImageIcon icon = new ImageIcon("./image/money.jpg");
        JLabel imageLabel = new JLabel(icon);

        mainPanel.add(imageLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton viewSummaryButton = new JButton("View Summary");
        JButton viewExpenseButton = new JButton("View Expenses");
        JButton viewIncomeButton = new JButton("View Incomes");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        buttonPanel.add(viewSummaryButton);
        buttonPanel.add(viewExpenseButton);
        buttonPanel.add(viewIncomeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        viewSummaryButton.addActionListener(e -> displaySummary());
        viewExpenseButton.addActionListener(e -> displayExpenses());
        viewIncomeButton.addActionListener(e -> displayIncomes());
        saveButton.addActionListener(e -> saveBudgetManager());
        loadButton.addActionListener(e -> loadBudgetManager());
    }

    //  MODIFIES: this
    //  EFFECTS: asks user to load previous file on startup
    private void displayLoadPrompt() {
        int choice = JOptionPane.showConfirmDialog(
                    this, "Load from saved file?", "Load file", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            loadBudgetManager();
        } else {
            enterNewBudget();
        }
    }

    //  MODIFIES: this
    //  EFFECTS: asks user to enter new spending limit
    private void enterNewBudget() {
        String limitStr = JOptionPane.showInputDialog("Please input spending limit");
        double limit = Double.parseDouble(limitStr);
        manager = new BudgetManager(limit);
        summary = new BudgetSummary(manager);
    }

    //  EFFECTS: displays budget summary
    private void displaySummary() {
        summary.calculateRemainingBudget();
        String msg = "Budget Summary\n\n" + "Spending Limit: $" + manager.getSpendingLimit() + "\n"
                                        +
                                        "Total Expenses: $" + summary.getTotalExpenses() + "\n"
                                        +
                                        "Total Income: $" + summary.getTotalIncomes() + "\n"
                                        +
                                        "Remaining Budget: $" + summary.getRemainingBudget();
        
        JOptionPane.showMessageDialog(this, msg, "Budget Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    //  EFFECTS: displays all expenses
    @SuppressWarnings("methodlength")
    private void displayExpenses() {
        JFrame expenseFrame = new JFrame("Expenses");
        expenseFrame.setSize(600, 400);

        DefaultListModel<String> expenseListModel = new DefaultListModel<>();

        for (Expense e : manager.getExpenses()) {
            expenseListModel.addElement("Name: " + e.getName() 
                    +  " | Category: " + e.getCategory() 
                    + " | Amount: " + e.getAmt());
        }

        JList<String> expenseList = new JList<>(expenseListModel);

        DefaultListCellRenderer renderer = (DefaultListCellRenderer) expenseList.getCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);

        JScrollPane scrollPane = new JScrollPane(expenseList);

        JPanel buttons = new JPanel();
        JButton addButton = new JButton("Add Expense");
        JButton removeButton = new JButton("Remove Selected");
        JButton menuButton = new JButton("Menu");

        buttons.add(addButton);
        buttons.add(removeButton);
        buttons.add(menuButton);

        expenseFrame.add(scrollPane, BorderLayout.CENTER);
        expenseFrame.add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addExpense(expenseListModel, expenseFrame));
        removeButton.addActionListener(e -> removeExpense(expenseList, expenseListModel, expenseFrame));
        menuButton.addActionListener(e -> expenseFrame.dispose());

        expenseFrame.setVisible(true);
    }   

    //  EFFECTS: displays all incomes
    @SuppressWarnings("methodlength")
    private void displayIncomes() {
        JFrame incomeFrame = new JFrame("Incomes");
        incomeFrame.setSize(600, 400);

        DefaultListModel<String> incomeListModel = new DefaultListModel<>();

        for (Income i : manager.getIncomes()) {
            incomeListModel.addElement("Name: " + i.getName() 
                        +  " | Category: " + i.getCategory() 
                        + " | Amount: " + i.getAmt());
        }

        JList<String> incomeList = new JList<>(incomeListModel);

        DefaultListCellRenderer renderer = (DefaultListCellRenderer) incomeList.getCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);

        JScrollPane scrollPane = new JScrollPane(incomeList);

        JPanel buttons = new JPanel();
        JButton addButton = new JButton("Add Income");
        JButton removeButton = new JButton("Remove Selected");
        JButton menuButton = new JButton("Menu");

        buttons.add(addButton);
        buttons.add(removeButton);
        buttons.add(menuButton);

        incomeFrame.add(scrollPane, BorderLayout.CENTER);
        incomeFrame.add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addIncome(incomeListModel, incomeFrame));
        removeButton.addActionListener(e -> removeIncome(incomeList, incomeListModel, incomeFrame));
        menuButton.addActionListener(e -> incomeFrame.dispose());

        incomeFrame.setVisible(true);
    }

    //  MODIFIES: this
    //  EFFECTS: adds an expense to list of expenses
    private void addExpense(DefaultListModel<String> expenseListModel, JFrame expenseFrame) {
        String name = JOptionPane.showInputDialog(this, "Enter name:");
        if (name == null) {
            return;
        }
        String category = JOptionPane.showInputDialog(this, "Enter catergory:");
        if (category == null) {
            return;
        }
        String amtStr = JOptionPane.showInputDialog(this, "Enter amount:");
        if (amtStr == null) {
            return;
        }

        double amt = Double.parseDouble(amtStr);
        Expense expense = new Expense(name, category, amt);
        manager.addExpense(expense);
        summary.calculateRemainingBudget();
        expenseListModel.addElement(name +  " | Category: " + category + " | Amount: " + amt);
        JOptionPane.showMessageDialog(this, "Expense added!");

        expenseFrame.toFront();
        expenseFrame.requestFocus();
    }

    //  MODIFIES: this
    //  EFFECTS: adds an income to list of incomes
    private void addIncome(DefaultListModel<String> incomeListModel, JFrame incomeFrame) {
        String name = JOptionPane.showInputDialog(this, "Enter name:");
        if (name == null) {
            return;
        }
        String category = JOptionPane.showInputDialog(this, "Enter catergory:");
        if (category == null) {
            return;
        }
        String amtStr = JOptionPane.showInputDialog(this, "Enter amount:");
        if (amtStr == null) {
            return;
        }

        double amt = Double.parseDouble(amtStr);
        Income income = new Income(name, category, amt);
        manager.addIncome(income);
        summary.calculateRemainingBudget();
        incomeListModel.addElement(name +  " | Category: " + category + " | Amount: " + amt);
        JOptionPane.showMessageDialog(this, "Income added!");
        
        incomeFrame.toFront();
        incomeFrame.requestFocus();
    }

    //  MODIFIES: this
    //  EFFECTS: removes selected expense from list
    private void removeExpense(JList<String> exList, DefaultListModel<String> exListModel, JFrame exFrame) {
        int selected = exList.getSelectedIndex();
        if (selected != -1) {
            String selectedExpense = exListModel.get(selected);
            String expenseName = selectedExpense.split(" \\|")[0];

            Expense toRemove = null;
            for (Expense e : manager.getExpenses()) {
                if (e.getName().equalsIgnoreCase(expenseName)) {
                    toRemove = e;
                    break;
                }
            }

            if (toRemove != null) {
                manager.removeExpense(toRemove);
                summary.calculateRemainingBudget();
                exListModel.remove(selected);
                JOptionPane.showMessageDialog(this, "Successfully removed");

                exFrame.toFront();
                exFrame.requestFocus();
            }
        }
    }

    //  MODIFIES: this
    //  EFFECTS: removes selected income from list
    private void removeIncome(JList<String> incomeList, DefaultListModel<String> incomeListModel, JFrame incomeFrame) {
        int selected = incomeList.getSelectedIndex();
        if (selected != -1) {
            String selectedExpense = incomeListModel.get(selected);
            String expenseName = selectedExpense.split(" \\|")[0];

            Income toRemove = null;
            for (Income i : manager.getIncomes()) {
                if (i.getName().equalsIgnoreCase(expenseName)) {
                    toRemove = i;
                    break;
                }
            }

            if (toRemove != null) {
                manager.removeIncome(toRemove);
                summary.calculateRemainingBudget();
                incomeListModel.remove(selected);
                JOptionPane.showMessageDialog(this, "Successfully removed");

                incomeFrame.toFront();
                incomeFrame.requestFocus();
            }
        }
    }

    //  EFFECTS: saves BudgetManager to file
    private void saveBudgetManager() {
        try {
            jsonWriter.open();
            jsonWriter.write(manager);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Successfully saved!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Couldn't save to file");
        }
    }

    //  MODIFIES: this
    //  EFFECTS: loads BudgetManager from file
    private void loadBudgetManager() {
        try {
            manager = jsonReader.read();
            summary = new BudgetSummary(manager);
            summary.calculateRemainingBudget();
            JOptionPane.showMessageDialog(this, "Loaded from file");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No saved data found");
        }
        
    }   

    //  EFFECTS: runs application
    public static void main(String[] args) {
        new BudgetTrackerGUI();
    }
}
