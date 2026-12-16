import java.util.*;
import java.util.*;

// Question: Find duplicate elements in an array
public class FindDuplicates {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 4, 3, 5};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dup = new LinkedHashSet<>();
        for (int x : a) if (!seen.add(x)) dup.add(x);
        System.out.println("Duplicates: " + dup);
    }
}
