class Solution {

/*
        abc
int 26 array
[1,1,1,0,...]





time: O(n + m)
space: O(1)



abc
  ^
[1,1,1,0,...]

	c  d  c  a  b  e  e
              L     R
        0  1  2  3  4  5  6  	
[1,1,1,0,0,...,0,...]

*/

public boolean checkInclusion(String s1, String s2) {
	int[] fixFrequencies = this.initFixFrequencies(s1);
	int[] currentFrequencies = new int[26];

	int left = 0;
    	for(int right = 0; right < s2.length(); right++) {
		currentFrequencies[s2.charAt(right) - 'a']++;
		
		if(Arrays.equals(fixFrequencies, currentFrequencies)) {
			return true;
		}
		
		if(right - left + 1 == s1.length()) {
			currentFrequencies[s2.charAt(left) - 'a']--;
			left++;
		}
	}

	return false;
}

/*

abc
  ^
[1,1,1,0,...]


*/

private int[] initFixFrequencies (String s1) {
	int[] frequencies = new int[26];
	
	for(int i = 0; i < s1.length(); i++) {
		frequencies[s1.charAt(i) - 'a']++;
	}

	return frequencies;
}

}
