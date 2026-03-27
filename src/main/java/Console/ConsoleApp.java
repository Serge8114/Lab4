package Console;

import Core.DataProcessor;
import Core.FileUtils;
import Models.InputArgs;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class ConsoleApp {

    public static void main(String[] args) {
        // Если аргументы не переданы, используем значения по умолчанию
        if (args.length == 0) {
            args = new String[]{"-i", "test/input01.txt", "-o", "output/result.txt"};
        }

        InputArgs inputArgs = new InputArgs(args);

        if (inputArgs.isShowHelp()) {
            inputArgs.printHelp();
            return;
        }

        if (!inputArgs.isValid()) {
            System.out.println("Использование: java -jar app.jar -i input.txt [-o output.txt]");
            System.out.println("  -i input.txt    : входной файл с числами");
            System.out.println("  -o output.txt   : выходной файл (опционально)");
            return;
        }

        try {
            List<String> inputLines = FileUtils.readLines(inputArgs.getInputFile());

            DataProcessor processor = new DataProcessor();
            String[] inputArray = inputLines.toArray(new String[0]);
            String[] resultArray = processor.processPipeline(inputArray);

            System.out.println("Результат обработки:");
            for (String result : resultArray) {
                System.out.println(result);
            }

            if (inputArgs.hasOutputFile()) {
                FileUtils.writeLines(inputArgs.getOutputFile(), Arrays.asList(resultArray));
                System.out.println("\nРезультаты сохранены в файл: " + inputArgs.getOutputFile());
            }

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ошибка при обработке данных: " + e.getMessage());
        }
    }
}