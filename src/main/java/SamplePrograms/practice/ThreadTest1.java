package SamplePrograms.practice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadTest1
{
    public static void main(String[] args) {
    MultiThreadingHandle obj = new MultiThreadingHandle();
    ExecutorService executor = Executors.newFixedThreadPool(10);
    Runnable runnableTask1 = () -> {
            obj.test1();
    };
    Runnable runnableTask2 = () -> {
            obj.test2();
    };
        executor.execute(runnableTask1);
        executor.execute(runnableTask2);
    }
}

class MultiThreadingHandle
{
    static int
            var = 5;
    public synchronized void test1() {
        var ++;
        System.out.println("Inside Test1 Method : " + var);
        while (true) {
            try {
                Thread.sleep(Long.MAX_VALUE);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public static synchronized void test2() {
        var ++;
        System.out.println("Inside Test2 Method : " + var);
        while (true) {
            try {
                Thread.sleep(Long.MAX_VALUE);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

