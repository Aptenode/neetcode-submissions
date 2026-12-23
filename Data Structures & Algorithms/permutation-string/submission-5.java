class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
	if (s1.length() > s2.length()) {
		return false;
	}

	int[] array1 = new int[26];
	int[] array2 = new int[26];
	for (char c1 : s1.toCharArray()) {
		array1[c1 - 'a']++;
	}
	

	// ededcba m=26
	// abc
	int left = 0;
	for (int right = 0; right < s2.length(); right++) {
		char c = s2.charAt(right);
		array2[c - 'a']++;
		while ((right - left + 1) > s1.length()) {
			array2[s2.charAt(left) - 'a']--;	
			left++;
		}
		
		
		if(Arrays.equals(array1, array2)) {
			return true;
		}
	}

	return false;

}	
}
