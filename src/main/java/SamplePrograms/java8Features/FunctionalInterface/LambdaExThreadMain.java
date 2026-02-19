package SamplePrograms.java8Features.FunctionalInterface;

public class LambdaExThreadMain {
    public static void main(String[] args) {
        Runnable th = () -> {
            for(int i = 0; i<=10; i++){
                System.out.println(i);
            }
        };
        th.run();
    }
}
