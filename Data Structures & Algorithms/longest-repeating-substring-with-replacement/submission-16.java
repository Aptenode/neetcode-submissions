class Solution {
public int characterReplacement(String s, int k) {
	if (k > s.length()) {
		throw new IllegalArgumentException("These inputs are incorrect!");
	}
	int[] frequencies = new int[26];
	int maxFreq = 0;
	int lengthRecord = 0;
	int left = 0;
	
	// X Y Y X
	// L     R
	for (int right = 0; right < s.length(); right++) {
		frequencies[s.charAt(right) - 'A']++;
		maxFreq = Math.max(frequencies[s.charAt(right) - 'A'], maxFreq);

		while((right - left + 1) - maxFreq > k) {
			frequencies[s.charAt(left) - 'A']--;
			left++;
		}
	
		lengthRecord = Math.max(lengthRecord, right - left + 1);
	}
	return lengthRecord;
}
                                                                                                                                    
}