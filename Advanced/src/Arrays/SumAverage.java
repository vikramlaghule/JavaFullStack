package Arrays;

// Question: Find sum and average of array elements
public class SumAverage {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int x : a) sum += x;
        System.out.println("Sum: " + sum + ", Average: " + (double) sum / a.length);
    }
}
