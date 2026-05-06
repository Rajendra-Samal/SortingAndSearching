package SearchingAndSorting.com;

import java.util.*;

public class OccurrenceOfCharacter {
    public static void main(String[] args) {
        String s = "kaaasdffm"; //, t = "ccc"
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1); // increment count
            } else {
                map.put(ch, 1); // first occurrence
            }
        }

        System.out.println(map);
    }
}
