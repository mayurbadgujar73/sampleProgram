package SamplePrograms.java8Features.Streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Employee{
    private long id;
    private int age;
    private String name;
    private String gender;
    private long salary;
    private String department;

    public Employee(long id, int age, String name, String gender, long salary, String department) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.gender = gender;
        this.salary = salary;
        this.department=department;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", age=" + age +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}

public class MoreStreamApiProblems {
    public static void main(String[] args) {
        List<Integer> list = List.of(11,18,20,24,85,66,13);

        //find out sum of odd number and sum of even numbers in given list
        int evenNo = list.stream().filter(s -> s % 2 == 0).mapToInt(Integer::intValue).sum();
        int oddNo = list.stream().filter(s -> s % 2 != 0).mapToInt(Integer::intValue).sum();

        System.out.println(evenNo+""+oddNo);
        //find out all the numbers starting with one
        list.stream().map(String::valueOf).filter(s-> s.startsWith("1")).map(Integer::valueOf).forEach(System.out::println);

        List<Employee> employeeList = new ArrayList<Employee>();

        employeeList.add(new Employee(1, 20,"Mayur", "Male", 30000, "IT"));
        employeeList.add(new Employee(2, 30,"Anjali", "Female", 40000,"HR"));
        employeeList.add(new Employee(3, 25,"Tushar", "Male", 50000,"IT"));
        employeeList.add(new Employee(4, 45,"Kanchan", "Female", 60000,"Finance"));
        employeeList.add(new Employee(5, 55,"Swarup", "Male", 20000,"HR"));
        employeeList.add(new Employee(6, 40,"Gaurav", "Male", 45000,"Finance"));

        //find out how many male and female emplyee in company
        long female = employeeList.stream().filter(emp -> emp.getGender().equals("Female")).count();
        System.out.println(female);
        Map<String, Long> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println(collect);
        Map<String, Double> collect1 = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingLong(Employee::getSalary)));
        System.out.println(collect1);


        //14. Java 8 Program to get Highest paid Employee in Each department using stream api?

        Map<String, Optional<Employee>> collect2 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                                                                                 Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(collect2);
        //16.Write a java 8 program to print employees count working in each department
        Map<String, Long> collect3 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(collect3);




    }
}