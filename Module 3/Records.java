import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
record Person(String name, int age) {}

public class Records {
        public static void main(String[] args) {
        Person p1 = new Person("Arun", 20);
        Person p2 = new Person("Priya", 17);
        Person p3 = new Person("Kavin", 22);
        System.out.println("Person Records:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        List<Person> persons = Arrays.asList(p1, p2, p3);

        List<Person> adults = persons.stream()
                                     .filter(person -> person.age() >= 18)
                                     .collect(Collectors.toList());
        System.out.println("\nAdults:");
        adults.forEach(System.out::println);
    }
}