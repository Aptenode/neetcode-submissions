class Solution {
public boolean checkInclusion(String s1, String s2) {
	if (s1.length() > s2.length()) {
		return false;
	}

	//s1 = "abc", s2 = "lecabee"

	int[] referent = new int[26];
	int[] window = new int[26];

	//s1 = "abc", s2 = "lecabee"
	for (char c : s1.toCharArray()) {
		referent[c - 'a']++;
	}
	
	// l e c a b e e  //abc
	//     L   R
	// 0 1 2 3 4 5 6	  	
	int left = 0;
	for (int right = 0; right < s2.length(); right++) {
		char s2Char = s2.charAt(right);
		window[s2Char - 'a']++;

		if (right - left + 1 > s1.length()) {
			window[s2.charAt(left) - 'a']--;
			left++;
		}


		if (Arrays.equals(window, referent)) {
			return true;
		}
	}
	return false;
}
}
