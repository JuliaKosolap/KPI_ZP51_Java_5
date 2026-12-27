
package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlTagCounter {

    public static void countTags(String address) {

        Map<String, Integer> tags = new TreeMap<>();

        Pattern pattern = Pattern.compile("<\\s*([a-zA-Z][a-zA-Z0-9]*)\\b");

        try {
            URL url = new URL(address);

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    Matcher matcher = pattern.matcher(line);

                    while (matcher.find()) {
                        String tag = matcher.group(1).toLowerCase();
                        tags.put(tag, tags.getOrDefault(tag, 0) + 1);
                    }
                }
            }

            System.out.println("Теги в лексикографічному порядку:");

            for (Map.Entry<String, Integer> entry : tags.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            System.out.println("\nТеги за зростанням частоти:");

            tags.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue())
                    .forEach(entry ->
                            System.out.println(entry.getKey() + " : " + entry.getValue()));

        } catch (Exception e) {
            System.out.println("Помилка читання сторінки: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        countTags("https://developer.mozilla.org/en-US/docs/Web/HTML");
    }
}

