package SamplePrograms.Java11Features;

import java.util.Optional;

public class OptionalClassEX {
    public static void main(String[] args) {
        String name = null;
        System.out.println(!Optional.ofNullable(name).isPresent());
        System.out.println(Optional.ofNullable(name).isEmpty());

        name = "anjali";
        System.out.println(!Optional.ofNullable(name).isPresent());
        System.out.println(Optional.ofNullable(name).isEmpty());
}}

//Optional class has isEmpty() method to check value is present.
// isEmpty() returns false if value is present otherwise true.
