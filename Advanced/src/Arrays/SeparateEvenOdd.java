package Arrays;
import java.util.*;

// Question: Separate even and odd numbers
public class SeparateEvenOdd {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        List<Integer> even = new ArrayList<>(), odd = new ArrayList<>();
        for (int x : a) if (x % 2 == 0) even.add(x); else odd.add(x);
        System.out.println("Even: " + even + ", Odd: " + odd);
    }
}
