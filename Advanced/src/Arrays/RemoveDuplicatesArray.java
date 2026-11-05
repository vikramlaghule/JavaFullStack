package Arrays;
import java.util.*;

// Question: Remove duplicates from an array
public class RemoveDuplicatesArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> set = new LinkedHashSet<>();
        for (int x : a) set.add(x);
        System.out.println(set);
    }
}
