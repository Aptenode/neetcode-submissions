class Solution {
public boolean checkInclusion(String s1, String s2) {
	if (s1.length() > s2.length()) {
		return false;
	}

	int[] referent = new int[26];
	int[] window = new int[26];


	for(char c : s1.toCharArray()) {
		referent[c - 'a']++;
	}
	
	// l e c a b e e
	//     L   R
	//abc
	int left = 0;
	for(int right = 0; right < s2.length(); right++) {
		char rChar = s2.charAt(right);
		window[rChar - 'a']++;
		
		if (right - left + 1 > s1.length()) {
			window[s2.charAt(left) - 'a']--;
			left++;
		}
		
		if (Arrays.equals(referent, window)) {
			return true;
		}
	}
	return false;
}
}
