package persistence;

import model.BudgetManager;
import org.json.JSONObject;

import java.io.*;

//  Represents a writer that writes JSON representation of BudgetManager to file
public class JsonWriter {
    private String destination;
    private PrintWriter writer;
    private static final int TAB = 4;

    //  EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    //  MODIFIES: this
    //  EFFECTS: opens the writer and throws FileNotFoundException if 
    //           the destination file can't be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    //  MODIFIES: this
    //  EFFECTS: writes JSON representation of BudgetManager to file
    public void write(BudgetManager bm) {
        JSONObject json = bm.toJson();
        saveToFile(json.toString(TAB));
    }

    //  MODIFES: this
    //  EFFECTS: closes the writer
    public void close() {
        writer.close();
    }

    //  MODIFIES: this
    //  EFFECTS: writes string to file
    public void saveToFile(String json) {
        writer.print(json);
    }   

}

// Source: JsonSerilizationDemo
