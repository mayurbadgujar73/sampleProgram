package SamplePrograms.ExceptionsInJava;

public class ExceptionDemo {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,0,12};
        int[] num = {1,2,3,4,0,4};
        for (int j = 0; j<arr.length-1 ;j++){
            devideByZero(arr[j], num[j]);
        }
    }

    static void devideByZero(int i, int k){
        try {
            System.out.println(i / k);
        }
        catch (ArithmeticException e){
            System.out.println("Arithmetic Exception :(");
            return;
        }
    }
}
