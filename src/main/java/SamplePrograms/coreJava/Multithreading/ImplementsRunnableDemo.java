package SamplePrograms.coreJava.Multithreading;

public class ImplementsRunnableDemo implements Runnable{

    @Override
    public void run(){
        System.out.println("implements runnable");
    }

    public static void main(String[] args) {
        ImplementsRunnableDemo demo = new ImplementsRunnableDemo();
        Thread t = new Thread(demo);
        t.start();
    }
}
