package Arrays;
import java.util.*;

// Question: Find common elements of two arrays
public class ArrayIntersection {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5}, b = {3, 4, 5, 6, 7};
        Set<Integer> s = new HashSet<>();
        for (int x : a) s.add(x);
        List<Integer> res = new ArrayList<>();
        for (int y : b) if (s.contains(y)) res.add(y);
        System.out.println("Common: " + res);
    }
}
