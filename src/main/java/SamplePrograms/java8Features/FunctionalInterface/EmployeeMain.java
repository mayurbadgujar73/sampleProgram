package SamplePrograms.java8Features.FunctionalInterface;

public class EmployeeMain {
    public static void main(String[] args) {
        Employee emp = () -> "Software Engineer";
        System.out.println(emp.getName());
    }
}
