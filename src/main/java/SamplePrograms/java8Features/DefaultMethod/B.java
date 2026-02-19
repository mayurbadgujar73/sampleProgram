package SamplePrograms.java8Features.DefaultMethod;

public interface B {
    public default void disp(){
        System.out.println("I am a default method in B interface");
    }

    public static void show(){
        System.out.println("show B");
    }
}
