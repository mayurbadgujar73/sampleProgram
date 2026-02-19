package SamplePrograms.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainCLass {
    public static void main(String[] args) {

        List<Subjects> subjectList = new ArrayList<>();
        subjectList.add(new Subjects("Math", 1));

        // Create immutable student
        Students student = new Students(1, "Mayur", subjectList);

        System.out.println("Before modification:");
        printStudent(student);

        // 🔥 Try modifying original list
        subjectList.add(new Subjects("Chemistry", 103));

        System.out.println("\nAfter modifying original list:");
        printStudent(student);

        // 🔥 Try modifying via getter (will throw exception)
        try {
            student.getSubjects().add(new Subjects("Biology", 104));
        } catch (UnsupportedOperationException e) {
            System.out.println("\nModification via getter not allowed!");
        }

        System.out.println("\nFinal Student Data:");
        printStudent(student);
    }
        static void printStudent(Students student) {
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Subjects:");
            for (Subjects s : student.getSubjects()) {
                System.out.println("  " + s.getName() + " - " + s.getId());
            }
}
}

final class Students{
    private final int id;
    private final String name;
    private final List<Subjects> subjects;

    public Students(int id, String name, List<Subjects> subjects){
        this.id = id;
        this.name = name;
        //this.subjects = Collections.unmodifiableList(subjects);
        this.subjects= List.copyOf(subjects); // deep copy to mutable objects
    }

    public int getId() { return id; }

    public String getName() {return name;}

    public List<Subjects> getSubjects(){ return subjects;}

    @Override
    public String toString() {
        return "Students{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}

final class Subjects {
    private final String name;
    private final int id;

    public Subjects(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
