package SamplePrograms.java8Features.Streams;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeObj {
    private int id;
    private String name;
    private int age;
    private long salary;
    private String gender;
    private String deptName;
    private String city;
    private int yearOfJoining;

    public EmployeeObj(int id, String name, int age, long salary, String gender, String deptName, String city, int yearOfJoining) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.gender = gender;
        this.deptName = deptName;
        this.city = city;
        this.yearOfJoining = yearOfJoining;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public void setYearOfJoining(int yearOfJoining) {
        this.yearOfJoining = yearOfJoining;
    }

    @Override
    public String toString() {
        return "EmployeeObj{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", gender='" + gender + '\'' +
                ", deptName='" + deptName + '\'' +
                ", city='" + city + '\'' +
                ", yearOfJoining=" + yearOfJoining +
                '}';
    }

    public static void main(String[] args) {
        List<EmployeeObj> empList = new ArrayList<>();
        empList.add(new EmployeeObj(1, "Yanksha", 28, 123, "F", "HR", "Bengalore", 2020));
        empList.add(new EmployeeObj(2, "Francesca", 29, 120, "F", "HR", "Hyderabad", 2015));
        empList.add(new EmployeeObj(3, "Ramesh", 30, 115, "M", "HR", "Chennai", 2014));
        empList.add(new EmployeeObj(4, "Melanie", 32, 125, "F", "HR", "Chennai", 2013));

        empList.add(new EmployeeObj(5, "Padma", 22, 150, "F", "IT", "Noida", 2013));
        empList.add(new EmployeeObj(6, "Milad", 27, 140, "M", "IT", "Gurugram", 2017));
        empList.add(new EmployeeObj(7, "Uzma", 26, 130, "F", "IT", "Pune", 2016));
        empList.add(new EmployeeObj(8, "Ali", 23, 145, "M", "IT", "Trivandam", 2015));
        empList.add(new EmployeeObj(9, "Ram", 25, 160, "M", "IT", "Bengalore", 2010));

        System.out.println("Group the Employees by city.");
        Map<String, Long> cityList = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getCity, Collectors.counting()));
        System.out.println(cityList);

        System.out.println("Find the count of male and female employees present in the organization.");
        Map<String, Long> MaleFemaleList = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getGender, Collectors.counting()));
        System.out.println(MaleFemaleList);

        System.out.println("Find the count of male and female present in each department");
        Map<String, Map<String, Long>> collect = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName, Collectors.groupingBy(EmployeeObj::getGender, Collectors.counting())));
        System.out.println(collect);

        System.out.println("Print the names of all distinct departments in the organization.");
        List<String> collect1 = empList.stream().map(EmployeeObj::getDeptName).distinct().collect(Collectors.toList());
        System.out.println(collect1);

        System.out.println("Print employee details whose age is greater than 28 in the organisation.");
        empList.stream().filter(emp -> emp.getAge() > 28).forEach(System.out::println);

        System.out.println("Find maximum age/oldest of employee in the organisation");
        EmployeeObj maxEmp = empList.stream().max(Comparator.comparingInt(EmployeeObj::getAge)).get();
        EmployeeObj minEmp = empList.stream().min(Comparator.comparingInt(EmployeeObj::getAge)).get();
        System.out.println(maxEmp);
        System.out.println(minEmp);

        System.out.println("Print Average age of Male and Female Employees in the organisation.");
        Map<String, Double> collect2 = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getGender, Collectors.averagingInt(EmployeeObj::getAge)));
        System.out.println(collect2);

        System.out.println("Print Average age of Male and Female Employees in each department.");
        Map<String, Map<String, Double>> collect3 = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName, Collectors.groupingBy(EmployeeObj::getGender, Collectors.averagingInt(EmployeeObj::getAge))));
        System.out.println(collect3);


        System.out.println("Print the number of employees in each department.");
        Map<String, Long> collect4 = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName, Collectors.counting()));
        System.out.println(collect4);

        System.out.println("Find longest serving employees in the organization.");
        Optional<EmployeeObj> seniorEmp = empList.stream().min(Comparator.comparingInt(EmployeeObj::getYearOfJoining));
        System.out.println("Longest-serving employee:" + seniorEmp.get());

        System.out.println("Find longest serving employee in each department");
        Map<String, Optional<EmployeeObj>> collect5 = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName,
                Collectors.minBy(Comparator.comparing(EmployeeObj::getYearOfJoining))));
        collect5.forEach((s, employeeObj) -> employeeObj.ifPresent(abc -> System.out.println(s+" "+abc.getName()+" "+abc.getYearOfJoining())));

        System.out.println("Find average age of gender in each department.");
        Map<String, Map<String, Double>> collect6 = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName, Collectors.groupingBy(EmployeeObj::getGender, Collectors.averagingInt(EmployeeObj::getAge))));
        System.out.println(collect6);

        System.out.println("Find employees whose age is greater than 30 and less than 30.");
        Map<Boolean, List<EmployeeObj>> partitionEmployeesByAge =
                empList.stream().collect(Collectors.partitioningBy(e -> e.getAge() > 30));

        Set<Map.Entry<Boolean, List<EmployeeObj>>> empSet = partitionEmployeesByAge.entrySet();

        for (Map.Entry<Boolean, List<EmployeeObj>> entry : empSet) {
            if (Boolean.TRUE.equals(entry.getKey())) {
                System.out.println("Employees greater than 30 years ::" + entry.getValue());
            } else {
                System.out.println("Employees less than 30 years ::" + entry.getValue());
            }
        }

        System.out.println("Find the department name which has the highest number of employees.");
        Map.Entry<String, Long> stringLongEntry = empList.stream().collect(Collectors.groupingBy(EmployeeObj::getDeptName, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(stringLongEntry.getKey()+" "+stringLongEntry.getValue());

        System.out.println("Find if there any employees from HR Department.");
        EmployeeObj hr = empList.stream().filter(emp -> emp.getDeptName().equals("HR")).findAny().orElse(null);
        System.out.println(hr);
    }
}
