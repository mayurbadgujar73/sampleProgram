package SamplePrograms;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringConcat {

    // Demonstrates common ways to concatenate strings in Java
    public static void main(String[] args) {
        String a = "Hello";
        String b = "World";

        // 1) Using + operator (simple and readable)
        System.out.println("Using +: " + a + " " + b);

        // 2) Using String.join (good for joining many parts with a delimiter)
        String joined = String.join(" ", a, b);
        System.out.println("String.join: " + joined);

        // 3) Using String.concat (chains allowed but less convenient with delimiters)
        String concated = a.concat(" ").concat(b);
        System.out.println("concat(): " + concated);

        // 4) Using StringBuilder (efficient for many concatenations in loops)
        StringBuilder sb = new StringBuilder();
        sb.append(a).append(' ').append(b);
        System.out.println("StringBuilder: " + sb.toString());

        // 5) Joining an array or stream of strings
        String[] parts = {"This", "is", "a", "sentence"};
        System.out.println("Join array: " + String.join(" ", parts));

        // 6) Using Streams and Collectors.joining
        System.out.println("Using stream: " + Stream.of(parts).collect(Collectors.joining(" ")));

        // 7) Varargs helper
        System.out.println("Varargs helper: " + concatenateVarargs("Java", "is", "fun"));
    }

    // Small helper that concatenates any number of strings with spaces
    public static String concatenateVarargs(String... parts) {
        if (parts == null || parts.length == 0) return "";
        return Stream.of(parts).collect(Collectors.joining(" "));
    }
}

