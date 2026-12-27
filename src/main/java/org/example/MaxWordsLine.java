package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MaxWordsLine {

    public static void main(String[] args) {

        String fileName = "src/main/resources/text.txt";
        String maxLine = "";
        int maxWords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.trim().split("\\s+");

                if (!line.trim().isEmpty() && words.length > maxWords) {
                    maxWords = words.length;
                    maxLine = line;
                }
            }

            System.out.println("Рядок з максимальною кількістю слів:");
            System.out.println(maxLine);
            System.out.println("Кількість слів: " + maxWords);

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}
