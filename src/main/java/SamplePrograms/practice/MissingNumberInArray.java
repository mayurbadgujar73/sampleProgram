package SamplePrograms.practice;

public class MissingNumberInArray {
    public static void main(String[] args) {
        int[] arr = {4,3,1,2,6};
        System.out.println(printMissingNumber(arr));
    }

    private static int printMissingNumber(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int actualSum = 0;

        for (int num : arr) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            actualSum += num;
        }

        int count = max - min + 1;

        int expectedSum = count * (min + max) / 2;

        return expectedSum - actualSum;

    }
}
