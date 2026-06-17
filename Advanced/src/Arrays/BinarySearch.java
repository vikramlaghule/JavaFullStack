import java.util.*;

// Question: Binary search in a sorted array
public class BinarySearch {
    public static void main(String[] args) {
        int[] a = {2, 5, 8, 12, 16, 23, 38};
        int key = 16, low = 0, high = a.length - 1, pos = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == key) { pos = mid; break; }
            else if (a[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println(pos == -1 ? "Not found" : "Found at index " + pos);
    }
}
