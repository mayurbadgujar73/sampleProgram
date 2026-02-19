package SamplePrograms;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Example {

    public static void main(String[] args) {

        List<Integer> al = Arrays.asList(1,3,2,4,3,1,2);

        List<Integer> collect = al.stream().sorted(Comparator.reverseOrder()).distinct().collect(Collectors.toList());
        System.out.println(collect);

        try{
            System.out.println("A");
            badMethod();
            System.out.println("B");
        }catch (Exception e){
            System.out.println("C");
        }finally {
            System.out.println("D");
        }

    }

    private static void badMethod() {
        throw new Error();
    }
}
