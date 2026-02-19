package SamplePrograms.java8Features.Predicate;

import java.util.Locale;
import java.util.function.Predicate;


//predicate is a boolean value function which has one abstract method 'test()'
public class PredicateDemo {
    public static void main(String[] args) {

        //example of test predicate
        Predicate<Integer> salary = x -> x>10;
        System.out.println(salary.test(2));

        Predicate<String> predicate = x -> x.contains("a");
        System.out.println(predicate.test("mayur"));

        //example of 'And' predicate
        Predicate<String> endWithLetterR = x -> x.toLowerCase().charAt(x.length()-1) == 'r';
        Predicate<String> startWithLetterM = x -> x.toLowerCase().charAt(0) == 'M';
        Predicate<String> and = endWithLetterR.and(startWithLetterM);
        System.out.println(and.test("mayur"));
    }
}
