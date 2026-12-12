
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CollectionOperations {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(
                Arrays.asList(10, 5, 8, 20, 15, 3, 12)
        );

        // Filter even numbers
        numbers.removeIf(number -> number % 2 == 0);

        System.out.println("Odd numbers: " + numbers);

        // Double odd numbers
        numbers.replaceAll(number -> number * 2);

        System.out.println("Doubled numbers: " + numbers);

        // Calculate sum
        int sum = 0;

        for (Integer number : numbers) {
            sum += number;
        }

        System.out.println("Sum: " + sum);
    }
}
