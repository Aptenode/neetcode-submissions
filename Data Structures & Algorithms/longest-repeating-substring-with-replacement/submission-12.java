class Solution {
public int characterReplacement(String s, int k) {
	if (s.length() < 1) {
		return 0;
	}	

	int left = 0;
	int maxFreq = 0;
	int[] checker = new int[26];
	int longestString = 0;

	//A A A B A B B - k=1
	    //   L         R

	for(int right = 0; right < s.length(); right++) {
		char c = s.charAt(right);
		checker[c - 'A']++;
		maxFreq	= Math.max(checker[c - 'A'], maxFreq);
		while((right - left + 1) - maxFreq > k) {
			checker[s.charAt(left) - 'A']--;
			left++;
		}
		longestString = Math.max(longestString, right - left + 1);
	}
	return longestString;

}
}
