package SamplePrograms.java8Features.StaticMethod;

public class Main implements InterfaceA{
    public static void main(String[] args) {
        InterfaceA.disp();// this is the only way to call static method of the interface in which it is defined
    }
}
