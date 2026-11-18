package Arrays;

// Question: Find the smallest element in an array
public class SmallestElement {
    public static void main(String[] args) {
        int[] a = {12, 45, 7, 89, 23};
        int min = a[0];
        for (int x : a) if (x < min) min = x;
        System.out.println("Smallest: " + min);
    }
}
