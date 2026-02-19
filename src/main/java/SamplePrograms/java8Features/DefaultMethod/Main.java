package SamplePrograms.java8Features.DefaultMethod;

public class Main implements A,B{
    public static void main(String[] args) {
         Main main = new Main();
         main.disp();
    }

    @Override
    public void disp(){ // if the same method is present in both the interface we need to define that method in main class also to avoid confusion
                        // while calling the method
        System.out.println("Disp method of main class called");
    }

}
