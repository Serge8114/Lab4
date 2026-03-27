package Core;

import java.util.*;

public class DataProcessor {

    public void processVariant13(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return;
        }

        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();

        for (Integer num : list) {
            if (num >= 0) {
                positives.add(num);
            } else {
                negatives.add(num);
            }
        }

        list.clear();
        int posIndex = 0;
        int negIndex = 0;

        while (negIndex < negatives.size() && posIndex < positives.size()) {
            list.add(negatives.get(negIndex++));
            list.add(positives.get(posIndex++));
        }

        while (negIndex < negatives.size()) {
            list.add(negatives.get(negIndex++));
        }

        while (posIndex < positives.size()) {
            list.add(positives.get(posIndex++));
        }
    }

    public String[] processPipeline(String[] inputLines) {
        List<Integer> numbers = stringsToIntegers(inputLines);

        if (numbers.isEmpty()) {
            return new String[0];
        }

        processVariant13(numbers);

        return integersToStrings(numbers);
    }

    public List<Integer> stringsToIntegers(String[] strings) {
        List<Integer> numbers = new ArrayList<>();
        if (strings == null) {
            return numbers;
        }

        for (String s : strings) {
            if (s != null) {
                s = s.trim();
                if (!s.isEmpty()) {
                    try {
                        numbers.add(Integer.parseInt(s));
                    } catch (NumberFormatException e) {
                        System.err.println("Предупреждение: пропущено некорректное значение: " + s);
                    }
                }
            }
        }
        return numbers;
    }

    public String[] integersToStrings(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return new String[0];
        }

        String[] result = new String[numbers.size()];
        for (int i = 0; i < numbers.size(); i++) {
            result[i] = String.valueOf(numbers.get(i));
        }
        return result;
    }

    public List<String> integersToStringList(List<Integer> numbers) {
        List<String> result = new ArrayList<>();
        if (numbers == null) {
            return result;
        }

        for (Integer num : numbers) {
            result.add(String.valueOf(num));
        }
        return result;
    }

    public List<Integer> stringListToIntegerList(List<String> strings) {
        List<Integer> numbers = new ArrayList<>();
        if (strings == null) {
            return numbers;
        }

        for (String s : strings) {
            if (s != null) {
                s = s.trim();
                if (!s.isEmpty()) {
                    try {
                        numbers.add(Integer.parseInt(s));
                    } catch (NumberFormatException e) {
                        System.err.println("Предупреждение: пропущено некорректное значение: " + s);
                    }
                }
            }
        }
        return numbers;
    }
}