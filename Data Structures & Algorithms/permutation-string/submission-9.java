class Solution {
public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
		return false;
	}

// l e c a b e e
//     L   R
// a b c
	int[] s1array = new int[26];
	int[] s2array = new int[26];

	for(int i = 0; i < s1.length(); i++) {
		s1array[s1.charAt(i) -'a']++;
	}

	int left = 0;

	for(int right = 0; right < s2.length(); right++) {
		s2array[s2.charAt(right) - 'a']++;
		while(right - left + 1 > s1.length()) {
			s2array[s2.charAt(left) - 'a']--;
			left++;
		}
		

		if (Arrays.equals(s1array, s2array)) {
			return true;
		}
	}
	return false;
}
}
