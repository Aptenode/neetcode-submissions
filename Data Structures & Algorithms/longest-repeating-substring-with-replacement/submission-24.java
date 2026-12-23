class Solution {

//time:O(n) where n is the length of my input
//space: O(1) using fix int[26] and basique variable


public int characterReplacement(String s, int k) {
	int[] frequencies = new int[26];
	int maxFreq = 0;
	int record = 0;

	int left = 0;

	// A  A  A  B  A  B  B // k = 1
	//    L           R
	// 0  1  2  3  4  5  6
	//maxfrequ=4
	//record=5
	//freq{a:3,b:1,}
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		frequencies[cRight - 'A']++;
		maxFreq = Math.max(maxFreq, frequencies[cRight - 'A']);

		if((right - left + 1) - maxFreq > k) {
			frequencies[s.charAt(left) - 'A']--;
			left++;
		}
		record = Math.max(record, right - left + 1);
	}
	return record;
}
                                                                                                                                    
}