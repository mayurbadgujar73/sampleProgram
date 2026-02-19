package SamplePrograms.java8Features.FunctionalInterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class LambdaComparator {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(4);
        list.add(2);
        list.add(6);
        list.add(3);

        Collections.sort(list, (a,b) -> b - a);
        System.out.println(list);

        List<Student> students = new ArrayList<Student>();
        students.add(new Student(21, "Mayur", "Pune", 1));
        students.add(new Student(30, "Anjali", "Hyderabad", 4));
        students.add(new Student(15, "Gaurav", "Mumbai", 3));
        students.add(new Student(23, "Swarup", "Bengaluru", 2));

        Collections.sort(students, (a,b) ->a.age - b.age );

        System.out.println(students);


    }
}

