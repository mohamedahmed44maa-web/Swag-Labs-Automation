package data;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.IOException;

public class DataDriven {
    public static JsonObject jsonReader() {
        String filePath = "src/testData/testData.json";
        try (FileReader reader = new FileReader(filePath)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException e) {
            throw new RuntimeException("Unable to read testData.json",e);
        }
    }
}