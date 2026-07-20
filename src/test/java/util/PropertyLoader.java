package util;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class PropertyLoader {
    private static Properties properties = new Properties();

    static {
        try (InputStream input = PropertyLoader.class.getClassLoader().getResourceAsStream("test.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл test.properties не найден в classpath");
            }

            try (Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
                properties.load(reader);
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки test.properties", e);
        }
    }

    public static String getCity(){
        return properties.getProperty("city");
    }

    public static String getProductName(){
        return properties.getProperty("product.name");
    }
}
