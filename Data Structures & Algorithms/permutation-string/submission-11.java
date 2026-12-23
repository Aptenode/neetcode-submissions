class Solution {
public boolean checkInclusion(String s1, String s2) {
	if (s1.length() > s2.length()) {
		return false;
	} 
	
	int[] s1Checker = new int[26];
	int[] s2Checker = new int[26];

	for(char c: s1.toCharArray()) {
		s1Checker[c - 'a']++;
	}
	

	//lecabee
	//abc
	int left = 0;
	for(int right = 0; right < s2.length(); right++) {
		while(right - left + 1 > s1.length()) {
			s2Checker[s2.charAt(left) - 'a']--;
			left++;
		}
		s2Checker[s2.charAt(right) - 'a']++;
		
		if (Arrays.equals(s1Checker, s2Checker)) {
			return true;
		}
	}

	return false;
}
}
