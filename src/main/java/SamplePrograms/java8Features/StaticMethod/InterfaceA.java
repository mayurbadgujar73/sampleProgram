package SamplePrograms.java8Features.StaticMethod;

public interface InterfaceA {

    static void disp(){
        System.out.println("In static method of Interface A");
    }
    // static method in the interface cannot be overidden and cannot be changed in the implementation class
}
