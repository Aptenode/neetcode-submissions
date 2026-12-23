class Solution {
public int characterReplacement(String s, int k) {

	int[] dictionary = new int[26];
	int maxFreq = 0;
	int record = 0;
	int left = 0;


	//A  A  A  B  A  B  B  // k=1
	//   L           R
	//0  1  2  3  4  5  6
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		dictionary[cRight - 'A']++;
		int currentFreq = dictionary[cRight - 'A'];
		maxFreq = Math.max(maxFreq, currentFreq);

		if ((right - left + 1) - maxFreq > k) {
			char cLeft = s.charAt(left);
			dictionary[cLeft - 'A']--;
			left++;
		}

		record = Math.max(record, right - left + 1);
	}

	return record;

}
                                                                                                                                    
}