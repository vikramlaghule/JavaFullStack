package Arrays;
import java.util.*;

// Question: Find two indices whose elements add up to target
public class TwoSum {
    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            int need = target - a[i];
            if (m.containsKey(need)) {
                System.out.println("Indices: " + m.get(need) + ", " + i);
                break;
            }
            m.put(a[i], i);
        }
    }
}
