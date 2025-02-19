package persistence;

import model.BudgetManager;
import org.json.JSONObject;

import java.io.*;

//  Represents a writer that writes JSON representation of BudgetManager to file
public class JsonWriter {

    //  EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: opens the writer and throws FileNotFoundException if 
    //           the destination file can't be opened for writing
    public void open() throws FileNotFoundException {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: writes JSON representation of BudgetManager to file
    public void write(BudgetManager bm) {
        //stub
    }

    //  MODIFES: this
    //  EFFECTS: closes the writer
    public void close() {
        //stub
    }

    //  MODIFIES: this
    //  EFFECTS: writes string to file
    public void saveToFile(String json) {
        //stub
    }   

}

// Source: JsonSerilizationDemo
