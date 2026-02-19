package SamplePrograms.java8Features.FunctionalInterface;

public class Student {
    int age;
    String name;
    String city;
    int rollNo;

    public Student(int age, String name, String city, int rollNo){
        this.age=age;
        this.city =city;
        this.name= name;
        this.rollNo=rollNo;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }
}
