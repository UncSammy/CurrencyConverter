
import java.util.Arrays;
import java.util.List;

public class NumberProcessor {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 5, 8, 20, 15, 3, 12
        );

        int sum = numbers.stream()
                .filter(number -> number % 2 != 0)
                .map(number -> number * 2)
                .mapToInt(number -> number)
                .sum();

        System.out.println("Original numbers: " + numbers);

        System.out.println("Sum after filtering and doubling: " + sum);
    }
}
