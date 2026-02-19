package SamplePrograms.java8Features.Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringEx {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");
        Optional<String> max = strings.stream().max(Comparator.comparing(String::length));
        System.out.println(max.get());

        System.out.println("Calculate the average age of a list of Person objects using Java streams:");

        List<Person> persons = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 35)
        );

        double v = persons.stream().mapToInt(Person::getAge).average().orElse(0);
        System.out.println(v);

        //merge and sort the below list
        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);

        List<Integer> collect = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
        System.out.println(collect);

        String abc = "mayur";
        String result = "";

        for(int i = abc.length()-1; i>=0; i--){
            result += abc.charAt(i);
        }
        System.out.println(result);




    }


}
