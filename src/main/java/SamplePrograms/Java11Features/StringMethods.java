package SamplePrograms.Java11Features;

import java.util.stream.Stream;

public class StringMethods {
    public static void main(String[] args) {
        //isBlank() method - to check whether string is blank or not
        String name = "mayur";
        String blank = " \t \n";
        System.out.println(name.isBlank());
        System.out.println(blank.isBlank());

        //lines() method
        String address="Ram nagar \n gangarde nagar \n pune 411061";
        Stream<String> line = address.lines();
        line.forEach(System.out::println);

        //repeat() method
        String hello="hello";
        System.out.println(hello.repeat(3));

        //stripLeading() method - removes whites spaces from the beginning
        String strip = "     Mayur";
        System.out.println(strip.stripLeading());

        //stripTrailing() method - removes whites spaces from the end
        String strip1 = "Mayur     ";
        System.out.println(strip1.stripTrailing());
    }
}
