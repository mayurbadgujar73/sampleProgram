package SamplePrograms.practice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Ask the candidate to convert a List of Students into Map of Students using Java 8.
// While Conversion ask to maintain the insertion order and remove duplicates.
// Give Candidate the Below Section and ask to add the code changes:
public class ConvertToMap {
    public static void main(String args[])
    {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, "Krisha"));
        studentList.add(new Student(2, "Aarya"));
        studentList.add(new Student(3, "Tisha"));
        studentList.add(new Student(3, "Ishana"));

        Map<Integer, String> studentMap = null; // Add the Code Changes After This
        studentMap = studentList.stream().collect(Collectors.toMap(Student::getId, Student::getName,
        (existing, replacement) -> replacement, LinkedHashMap::new));

        studentMap.forEach( (x, y) -> System.out.println("Student ID : " + x + ", Student Name : " + y));
    }
}

class Student
{
    private Integer id;
    private String name;
    public Student(Integer id, String name)
    {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}

