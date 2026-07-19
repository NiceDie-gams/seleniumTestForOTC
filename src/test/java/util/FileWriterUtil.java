package util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class FileWriterUtil {
    public static void writeProductsToFile(Map<String, String> products, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Map.Entry<String, String> entry : products.entrySet()) {
                writer.write(entry.getKey() + ", " + entry.getValue() + "\n");
            }
        }
    }
}