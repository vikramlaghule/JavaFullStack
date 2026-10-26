package Arrays;
import java.util.*;

// Question: Merge two sorted arrays
public class MergeSortedArrays {
    public static void main(String[] args) {
        int[] a = {1, 3, 5}, b = {2, 4, 6, 8};
        int[] r = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) r[k++] = a[i] < b[j] ? a[i++] : b[j++];
        while (i < a.length) r[k++] = a[i++];
        while (j < b.length) r[k++] = b[j++];
        System.out.println(Arrays.toString(r));
    }
}
