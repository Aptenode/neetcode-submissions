class Solution {
public boolean checkInclusion(String s1, String s2) {
	if (s1.length() > s2.length()) {
		return false;
	}

	int[] checker1 = new int[26];
	int[] checker2 = new int[26];
	
	for(char c: s1.toCharArray()) {
		checker1[c - 'a']++;
	}

	int left = 0;

	// l e c a b e e
	//     L   R	
	// a b c
	
	for(int right = 0; right < s2.length(); right++) {
		if (right - left + 1 > s1.length()) {
			checker2[s2.charAt(left) - 'a']--;
			left++;
		}
		checker2[s2.charAt(right) - 'a']++;
		if (Arrays.equals(checker1, checker2)) {
			return true;
		}
	}
	
	return false;
}
}
