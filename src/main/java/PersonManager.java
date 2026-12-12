
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonManager {

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();

        people.add(new Person("Ali", 25, "New York"));
        people.add(new Person("Ahmed", 30, "London"));
        people.add(new Person("John", 20, "New York"));
        people.add(new Person("Sara", 28, "Paris"));
        people.add(new Person("Omar", 22, "New York"));

        // Sort by age in ascending order
        people.sort(Comparator.comparingInt(person -> person.getAge()));

        System.out.println("Sorted by age:");
        people.forEach(person -> System.out.println(person));

        // Filter people by city
        people.removeIf(person -> !person.getCity().equals("New York"));

        System.out.println("\nPeople from New York:");

        people.forEach(person -> System.out.println(person));
    }
}
