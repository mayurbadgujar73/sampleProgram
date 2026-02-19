package SamplePrograms;

// this programs simplifies the use of variable length args
public class VariableLengthArgs {
    static int sum(int ...arr){ // this is variable length args it says send any number of args w will collect in array
        int result = 0;
        for(int i: arr){
            result+=i;
        }
        return result; 
    }


    public static void main(String[] args) {
        System.out.println("sum of "+sum());// we'll add more numbers to add
        System.out.println("sum of 1,2 and 3 is "+sum(1,2, 3)); //we'll add more numbers to add
        System.out.println("sum of 1,2,3 and 4 is "+sum(1,2,3, 4)); //we'll add more numbers to add
        System.out.println("sum of 1,2,3,4 and 5 is "+sum(1,2,3,4,5));

        //how many such number we'll add here, and how many parameters we will add in method signature of sum method
        //in shor what we can do is we can use variable length args to solve this problem


    }
}
