package Arrays;
import java.util.*;

// Question: Find leaders (element greater than all on its right)
public class LeadersInArray {
    public static void main(String[] args) {
        int[] a = {16, 17, 4, 3, 5, 2};
        List<Integer> l = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for (int i = a.length - 1; i >= 0; i--)
            if (a[i] > max) { max = a[i]; l.add(a[i]); }
        Collections.reverse(l);
        System.out.println("Leaders: " + l);
    }
}
