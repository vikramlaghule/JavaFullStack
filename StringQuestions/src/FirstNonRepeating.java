import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {

    public static char firstNonRepeating(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            if (e.getValue() == 1) {
                return e.getKey();
            }
        }
        return '\0'; // no unique character
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeating("swiss"));        // w
        System.out.println(firstNonRepeating("programming"));  // p
    }
}