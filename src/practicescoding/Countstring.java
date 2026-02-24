package practicescoding;

import java.util.HashSet;

public class Countstring {

	public static void main(String[] args) {

		String input="ababa";
		HashSet<Character> set = new HashSet<>();
        int count = 1;
 
        for (char c : input.toCharArray()) {
            if (set.contains(c)) {
                count++;        // start new segment
                set.clear();
            }
            set.add(c);
        }
        System.out.println();
       System.out.println(count);
		


	}}


