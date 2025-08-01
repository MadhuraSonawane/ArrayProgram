package Array;

import java.util.HashSet;

public class CommonEleTwoArray {

	public static void main(String[] args) {

		String[] s1 = { "java", "test", "madhu", "java" };

		String[] s2 = { "java", "test", "test1" };

		HashSet<String> hs = new HashSet<>();

		for (int i = 0; i < s1.length; i++) {

			for (int j = 0; j < s2.length; j++) {

				if (s1[i] == s2[j]) {

					hs.add(s1[i]);

					break;
				}

			}

		}

		for (String str : hs) {

			System.out.println(str );

		}
	}

}
