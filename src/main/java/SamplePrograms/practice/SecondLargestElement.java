package SamplePrograms.practice;

import java.util.*;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {1,12,0,35,10,34,1};
        System.out.println("Second largest element is: "+findSecondLargest(arr));
    }

    private static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2)
            throw new IllegalArgumentException("Arrays must contain atleast 2 elemrnts");

        int largest = Integer.MIN_VALUE;
        System.out.println(Integer.MIN_VALUE);
        int secondLargest = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > largest){
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num != largest){
                secondLargest = num;
            }
        }

            if (secondLargest == Integer.MIN_VALUE){
                throw new RuntimeException("Second largest element now found");
            }
        return secondLargest;

    }
}
