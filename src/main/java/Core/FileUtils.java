package Core;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileUtils {

    public static List<String> readLines(String filename) throws IOException {
        Path path = Paths.get(filename);

        if (!Files.exists(path)) {
            throw new IOException("Входной файл не найден: " + filename);
        }

        if (Files.isDirectory(path)) {
            throw new IOException("Указан путь к директории, а не к файлу: " + filename);
        }

        return Files.readAllLines(path);
    }

    public static void writeLines(String filename, List<String> lines) throws IOException {
        if (lines == null) {
            lines = new ArrayList<>();
        }

        Path path = Paths.get(filename);

        Path parentDir = path.getParent();
        if (parentDir != null && !Files.exists(parentDir)) {
            Files.createDirectories(parentDir);
        }

        Files.write(path, lines);
        System.out.println("Файл сохранен: " + path.toAbsolutePath());
    }

    public static List<Integer> readIntegers(String filename) throws IOException {
        List<String> lines = readLines(filename);
        List<Integer> numbers = new ArrayList<>();

        for (String line : lines) {
            line = line.trim();
            if (!line.isEmpty()) {
                try {
                    numbers.add(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    System.err.println("Предупреждение: пропущено некорректное число: " + line);
                }
            }
        }
        return numbers;
    }

    public static void writeIntegers(String filename, List<Integer> numbers) throws IOException {
        List<String> lines = new ArrayList<>();
        if (numbers != null) {
            for (Integer num : numbers) {
                lines.add(String.valueOf(num));
            }
        }
        writeLines(filename, lines);
    }

    public static boolean fileExists(String filename) {
        return Files.exists(Paths.get(filename));
    }
}