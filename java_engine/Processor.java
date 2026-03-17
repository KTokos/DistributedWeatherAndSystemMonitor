// Imports
import java.nio.file.Files;
import java.nio.file.Paths;

public class Processor {
    public static void main(String[] args) throws Exception {
        // In a real project, you'd use a JSON library like Jackson or GSON
        // For simplicity, we're just reading the file as a string
        String content = new String(Files.readAllBytes(Paths.get("../data/data.json")));

        // Simple logic: Pretend we're adding a timestamp and "validating" the data
        // In a real project, you'd have more complex processing here
        String processedData = "Log: " + content + " | Processed at: " + System.currentTimeMillis();

        // Save the processed data to a new file
        Files.write(Paths.get("../data/processed.txt"), processedData.getBytes());
        System.out.println("Java: Data processed and saved to processed.txt");
    }
}