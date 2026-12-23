class Solution {
public boolean checkInclusion(String s1, String s2) {
    if (s1.length() > s2.length()) {
        return false;
    }
	
    int[] s1Array = new int[26];
    int[] s2Array = new int[26];

    // l e c a b e e
    //     L   R
    // a b c
    for(char c : s1.toCharArray()) {
        s1Array[c -'a']++;
    }

    int left = 0;
    for(int right = 0; right < s2.length(); right++) {
	s2Array[s2.charAt(right) - 'a']++;
    while (right - left + 1 > s1.length()) {
		s2Array[s2.charAt(left) - 'a']--;
		left++;
	}	
	if (Arrays.equals(s2Array, s1Array) == true) {
		return true;
	}
    }

	return false;
}
}
