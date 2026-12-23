class Solution {
public boolean checkInclusion(String s1, String s2) {

	int[] dictionary = new int[26];


	//a  b  c
	//      ^
	//[1,1,1..]
	//l  e  c  a  b  e  e
	//0  1  2  3  4  5  6
	

	for(char c : s1.toCharArray()) {
		dictionary[c - 'a']++;
	}

	
	
	int left = 0;
	int[] window = new int[26];
	
	//l  e  c  a  b  e  e
	//      L     R
	//1  1  2  3  4  5  6
	////[1,1,1,0,0..0,0]	

	for(int right = 0; right < s2.length(); right++) {
		window[s2.charAt(right) - 'a']++;
	
		if(right - left + 1 > s1.length()) {
			window[s2.charAt(left) - 'a']--;
			left++;
		}

		if (Arrays.equals(dictionary, window)) {
			return true;
		}
	}

	return false;
}
}
