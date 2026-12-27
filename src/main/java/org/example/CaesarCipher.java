
package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CaesarCipher {

    private static final int KEY = 3;

    // Шифрування тексту
    public static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                result.append((char) ('a' + (ch - 'a' + key) % 26));
            } else if (ch >= 'A' && ch <= 'Z') {
                result.append((char) ('A' + (ch - 'A' + key) % 26));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    // Дешифрування тексту
    public static String decrypt(String text, int key) {
        return encrypt(text, 26 - key % 26);
    }

    // Фільтр для запису тексту
    static class MyFilterWriter extends FilterWriter {
        public MyFilterWriter(Writer out) {
            super(out);
        }
    }

    // Фільтр для читання тексту
    static class MyFilterReader extends FilterReader {
        public MyFilterReader(Reader in) {
            super(in);
        }
    }

    public static void main(String[] args) {

        String originalFile = "src/main/resources/original.txt";
        String encryptedFile = "src/main/resources/encrypted.txt";
        String decryptedFile = "src/main/resources/decrypted.txt";

        try {
            // Читання початкового тексту
            String content = Files.readString(
                    Path.of(originalFile), StandardCharsets.UTF_8);

            System.out.println("Оригінальний текст:");
            System.out.println(content);

            // Шифрування
            String encrypted = encrypt(content, KEY);

            // Запис зашифрованого тексту через FilterWriter
            try (Writer fileWriter = Files.newBufferedWriter(
                    Path.of(encryptedFile), StandardCharsets.UTF_8);
                 MyFilterWriter filterWriter = new MyFilterWriter(fileWriter)) {

                filterWriter.write(encrypted);
            }

            // Читання через FilterReader
            StringBuilder encryptedContent = new StringBuilder();

            try (Reader fileReader = Files.newBufferedReader(
                    Path.of(encryptedFile), StandardCharsets.UTF_8);
                 MyFilterReader filterReader = new MyFilterReader(fileReader)) {

                int symbol;

                while ((symbol = filterReader.read()) != -1) {
                    encryptedContent.append((char) symbol);
                }
            }

            // Дешифрування
            String decrypted = decrypt(encryptedContent.toString(), KEY);

            // Запис розшифрованого тексту
            Files.writeString(
                    Path.of(decryptedFile),
                    decrypted,
                    StandardCharsets.UTF_8);

            System.out.println("\nЗашифрований текст:");
            System.out.println(encryptedContent);

            System.out.println("\nРозшифрований текст:");
            System.out.println(decrypted);

            System.out.println("\nФайли успішно створені!");

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлами: " + e.getMessage());
        }
    }
}
