package Models;

public class InputArgs {
    private String inputFile;
    private String outputFile;
    private boolean hasOutputFile;
    private boolean showHelp;

    public InputArgs(String[] args) {
        parseArgs(args);
    }

    private void parseArgs(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-h") || args[i].equals("--help")) {
                showHelp = true;
            } else if (args[i].equals("-i") || args[i].equals("--input")) {
                if (i + 1 < args.length) {
                    inputFile = args[i + 1];
                    i++;
                }
            } else if (args[i].equals("-o") || args[i].equals("--output")) {
                if (i + 1 < args.length) {
                    outputFile = args[i + 1];
                    hasOutputFile = true;
                    i++;
                }
            } else if (!args[i].startsWith("-") && inputFile == null) {
                inputFile = args[i];
            }
        }
    }

    public String getInputFile() {
        return inputFile;
    }

    public String getOutputFile() {
        return outputFile;
    }

    public boolean hasOutputFile() {
        return hasOutputFile;
    }

    public boolean isShowHelp() {
        return showHelp;
    }

    public boolean isValid() {
        return inputFile != null && !inputFile.isEmpty();
    }

    public void printHelp() {
        System.out.println("Вариант 13: Чередование положительных и отрицательных чисел");
        System.out.println("\nИспользование:");
        System.out.println("  java ConsoleApp -i input.txt [-o output.txt]");
        System.out.println("  java ConsoleApp input.txt");
        System.out.println("\nПараметры:");
        System.out.println("  -i, --input   Входной файл с числами");
        System.out.println("  -o, --output  Выходной файл (опционально)");
        System.out.println("  -h, --help    Показать справку");
    }
}