package SamplePrograms;

public class InstanceOf {
    public static void main(String[] args) {
        car c = new car();
        tata t = new tata();
        car c1 = new tata();

        System.out.println(c instanceof tata);
        System.out.println(t instanceof tata);
        System.out.println(c1 instanceof car);
    }
}
class car {
}
class tata extends car{}
