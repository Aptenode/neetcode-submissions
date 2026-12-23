class Solution {
public int characterReplacement(String s, int k) {
	if (s.length() < 2) {
		return 1;
	}
	
	int[] counter = new int[26];
	int maxFreq = 0;
	int result = 0;

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		counter[s.charAt(right) - 'A']++;
		maxFreq = Math.max(maxFreq, counter[s.charAt(right) - 'A']);

		while((right - left + 1) - maxFreq > k) {
			counter[s.charAt(left) - 'A']--;
			left++;
		}

		result = Math.max(result, right - left + 1);
	}
	return result;
}
                                                                                                                                    
}