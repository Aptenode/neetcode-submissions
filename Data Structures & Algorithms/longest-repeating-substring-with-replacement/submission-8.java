class Solution {
public int characterReplacement(String s, int k) {
	if(s.length() < 2) {
		return 1;
	}

// ABAA k=0
// LR
	
	int[] frequency = new int[26];
	int left= 0;
	int maxFrequency = 0;
	int longestLength = 0;

	for(int right = 0; right < s.length(); right++) {
		
		frequency[s.charAt(right) - 'A']++;
		maxFrequency = Math.max(maxFrequency, frequency[s.charAt(right) - 'A']);
		
		while((right - left + 1) - maxFrequency > k) {
			frequency[s.charAt(left) - 'A']--;
			left++;
		}

		longestLength = Math.max(longestLength, right - left + 1);
	}
	return longestLength;

}
}
