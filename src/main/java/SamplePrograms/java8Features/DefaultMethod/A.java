package SamplePrograms.java8Features.DefaultMethod;

public interface A {

    public default void disp(){
        System.out.println("I am a default method in A interface");
    }

    public static void show(){
        System.out.println("show A");
    }
}
