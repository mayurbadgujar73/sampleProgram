package SamplePrograms.coreJava.Multithreading;

public class ExtendsThreadDemo extends Thread{
    @Override
    public void run(){
        System.out.println("I am a new thread");
    }

    public static void main(String[] args) {
        ExtendsThreadDemo td = new ExtendsThreadDemo();
        td.start();
    }
}
