
import java.util.Arrays;

public class ArrayMean {

    public static void main(String[] args) {

        double[] numbers = {10, 20, 30, 40, 50};

        double mean = Arrays.stream(numbers)
                .average()
                .orElse(0.0);

        System.out.println("Mean: " + mean);
    }
}
