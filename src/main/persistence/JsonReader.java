package persistence;

import model.BudgetManager;
import model.Expense;
import model.Income;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

//  Represents a reader that reads BudgetManager 
//  from JSON data stores in file
public class JsonReader {
    private String source;

    //  EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    //  EFFECTS: reads BudgetManager from file and returns it
    //           throws an IOException if error occurs while reading
    public BudgetManager read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseBudgetManager(jsonObject);
    }

    //  EFFECTS: reads source file as string and returns it
    public String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    //  EFFECTS: parses BudgetManager from JSON object and returns it
    public BudgetManager parseBudgetManager(JSONObject jsonObject) {
        double limit = jsonObject.getDouble("limit");
        BudgetManager bm = new BudgetManager(limit);

        addExpenses(bm, jsonObject);
        addIncomes(bm, jsonObject);
        addCategories(bm, jsonObject);
        return bm;
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses expenses from JSON object and adds them to BudgetManager
    private void addExpenses(BudgetManager bm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("expenses");
        for (Object json : jsonArray) {
            JSONObject nextExpense = (JSONObject) json;
            addExpense(bm, nextExpense);
        }
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses incomes from JSON object and adds them to BudgetManager
    private void addIncomes(BudgetManager bm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("incomes");
        for (Object json : jsonArray) {
            JSONObject nextIncome = (JSONObject) json;
            addIncome(bm, nextIncome);
        }
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses categories from JSON object and adds them to BudgetManager
    private void addCategories(BudgetManager bm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("categories");
        for (Object json : jsonArray) {
            String category = (String) json;
            bm.addCategory(category);
        }
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses single expense from JSON object and adds it to BudgetManager
    private void addExpense(BudgetManager bm, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String category = jsonObject.getString("category");
        double amt = jsonObject.getDouble("amt");
        Expense expense = new Expense(name, category, amt);
        bm.addExpense(expense);
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses single income from JSON object and adds it to BudgetManager
    private void addIncome(BudgetManager bm, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String category = jsonObject.getString("category");
        double amt = jsonObject.getDouble("amt");
        Income income = new Income(name, category, amt);
        bm.addIncome(income);
    }
}

// Source: JsonSerializationDemo