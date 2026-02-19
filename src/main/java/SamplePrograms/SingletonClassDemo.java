package SamplePrograms;

public class SingletonClassDemo {
    private static SingletonClassDemo demo;
    private SingletonClassDemo(){
        System.out.println("In private constructor");
    }

    public static SingletonClassDemo getInstance(){

            if (demo == null) {
                synchronized (SingletonClassDemo.class) {
                    demo = new SingletonClassDemo();
                }
            }
            return demo;
    }

    public static void main(String[] args) {
        SingletonClassDemo d = SingletonClassDemo.getInstance();
        SingletonClassDemo d1 = SingletonClassDemo.getInstance();
        System.out.println(d.hashCode());
        System.out.println(d1.hashCode());
    }
}
