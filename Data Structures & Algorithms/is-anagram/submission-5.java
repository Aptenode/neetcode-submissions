class Solution {
public boolean isAnagram(String s, String t) {
    	if (s.length() != t.length()) {
		return false;
	}

	int[] checker = new int[26];

	//racecar
	//carrace
	
	for(int i = 0; i < s.length(); i++) {
		checker[s.charAt(i) - 'a']++;
		checker[t.charAt(i) - 'a']--;
	}


	for (int element: checker) {
		if (element != 0) {
			return false;
		}
	}
	
	return true;

}
}
