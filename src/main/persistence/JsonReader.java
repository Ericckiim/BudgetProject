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

    //  EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        //stub
    }

    //  EFFECTS: reads BudgetManager from file and returns it
    //           throws an IOException if error occurs while reading
    public BudgetManager read() throws IOException {
        return null; //stub
    }

    //  EFFECTS: reads source file as string and returns it
    public String readFile(String source) throws IOException {
        return null;
    }

    //  EFFECTS: parses BudgetManager from JSON object and returns it
    public BudgetManager parseBudgetManager(JSONObject jsonObject) {
        return null;
    }

    //  MODIFIES: BudgetManager
    //  EFFECTS: parses expenses from JSON object and adds them to BudgetManager
    private void addExpenses(BudgetManager bm, JSONObject jsonObject) {
        //stub
    }
    //  MODIFIES: BudgetManager
    //  EFFECTS: parses incomes from JSON object and adds them to BudgetManager
    private void addIncomes(BudgetManager bm, JSONObject jsonObject) {
        //stub
    }

    private void addCategories(BudgetManager bm, JSONObject jsonObject) {
        //stub
    }
}

// Source: JsonSerializationDemo