import java.util.*;
import java.util.stream.Collectors;

public class Lab4Streams {

    // Пункт 1
    public static OptionalDouble average(List<Integer> numbers){
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average();
    }

    // Пункт 2
    public static List<String> transformStrings(List<String> strings) {
        return strings.stream()
                .map(s -> "_new_" + s.toUpperCase())
                .collect(Collectors.toList());
    }

    // Пункт 3
    public static List<Integer> uniqueSquares(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> Collections.frequency(numbers, n) == 1)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    // Пункт 4
    public static <T> T getLastElement(Collection<T> collection) {
        return collection.stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new NoSuchElementException("Collection is empty"));
    }

    // Пункт 5
    public static int sumOfEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .sum();
    }

    // Пункт 6
    public static Map<Character, String> stringsToMap(List<String> strings) {
        return strings.stream()
                .collect(Collectors.toMap(
                        s -> s.charAt(0),
                        s -> s.substring(1),
                        (existing, replacement) -> existing));
    }

    public static String execute(String numbersInput, String stringsInput, String numbersWithDuplicatesInput,
                                 String elementsInput, String arrayInput, String wordsInput) {
        StringBuilder output = new StringBuilder();

        try {
            // Метод 1: Среднее значение
            List<Integer> numbers = parseIntegerList(numbersInput);
            OptionalDouble avg = average(numbers);
            output.append("1. Среднее значение чисел " + numbers + ": " + avg.orElse(Double.NaN) + "\n\n");

            // Метод 2: Трансформация строк
            List<String> strings = parseStringList(stringsInput);
            List<String> transformed = transformStrings(strings);
            output.append("2. Трансформированные строки " + strings + ": " + transformed + "\n\n");

            // Метод 3: Квадраты уникальных элементов
            List<Integer> numbersWithDuplicates = parseIntegerList(numbersWithDuplicatesInput);
            List<Integer> squares = uniqueSquares(numbersWithDuplicates);
            output.append("3. Квадраты уникальных элементов " + numbersWithDuplicates + ": " + squares + "\n\n");

            // Метод 4: Последний элемент
            List<String> elements = parseStringList(elementsInput);
            try {
                String lastElement = getLastElement(elements);
                output.append("4. Последний элемент коллекции " + elements + ": " + lastElement + "\n\n");
            } catch (NoSuchElementException e) {
                output.append("4. Последний элемент коллекции " + elements + ": " + e.getMessage() + "\n\n");
            }

            // Метод 5: Сумма четных чисел
            int[] array = parseIntArray(arrayInput);
            int sum = sumOfEvenNumbers(array);
            output.append("5. Сумма четных чисел массива " + Arrays.toString(array) + ": " + sum + "\n\n");

            // Метод 6: Строки в карту
            List<String> words = parseStringList(wordsInput);
            try {
                Map<Character, String> map = stringsToMap(words);
                output.append("6. Строки в карту " + words + ": " + map + "\n\n");
            } catch (Exception e) {
                output.append("6. Строки в карту " + words + ": Ошибка - " + e.getMessage() + "\n\n");
            }
        } catch (Exception e) {
            output.append("Ошибка при обработке данных: ").append(e.getMessage()).append("\n");
        }

        return output.toString();
    }

    private static List<Integer> parseIntegerList(String input) {
        return Arrays.stream(input.split("[,\\s]+"))
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private static List<String> parseStringList(String input) {
        return Arrays.stream(input.split("[,\\s]+"))
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    private static int[] parseIntArray(String input) {
        return parseIntegerList(input).stream().mapToInt(Integer::intValue).toArray();
    }
}