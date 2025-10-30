import java.io.*;
import java.util.*;

public class ErrorLogExtractor {
    public static void main(String[] args) {
    	System.out.println("URK24CS1254 - MEENAKSHI B");
        String inputFile = "C:\\Users\\Admin\\eclipse-workspace\\Exeperiment9\\logs.txt";
        String outputFile = "error_report.txt";
        List<String> errorLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            
            // Read file line by line
            while ((line = br.readLine()) != null) {
                // Check if the line contains "ERROR"
                if (line.contains("ERROR")) {
                    errorLines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            if (errorLines.isEmpty()) {
                bw.write("No critical errors today.");
            } else {
                for (String error : errorLines) {
                    bw.write(error);
                    bw.newLine();
                }
            }
            System.out.println("Error report generated successfully in " + outputFile);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}