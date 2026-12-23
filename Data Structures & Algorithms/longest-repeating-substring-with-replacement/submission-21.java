class Solution {
public int characterReplacement(String s, int k) {
	if (s.length() < 2) {
		return 1;
	}

	int[] dictionary = new int[26];
	int record = 0;
	int maxFreq = 0;

	int left= 0;

	//A A A B A B B //k=1
	//L         R
	//0 1 2 3 4 5 6
	//record=5  maxFreq=4
	for(int right = 0; right <  s.length(); right++) {
		char rightChar = s.charAt(right);
		dictionary[rightChar - 'A']++;
		int currentFreq = dictionary[rightChar - 'A'];
		maxFreq = Math.max(maxFreq, currentFreq);


		if ((right - left + 1) - maxFreq > k) {
			dictionary[s.charAt(left) - 'A']--;
			left++;
		}

		record = Math.max(record, right - left +1);
	}
	
	return record;
}
                                                                                                                                    
}