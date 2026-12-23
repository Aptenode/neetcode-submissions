class Solution {
public int characterReplacement(String s, int k) {

	int[] dictionnary = new int[26];
	int record = 0;
	int maxFreq = 0;
	
	//A  A  A  B  A  B  B // k=1
	//   L           R
	//0  1  2  3  4  5  6
	//[3,2,0...0] //maxFreq=4 // record=5
	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		dictionnary[s.charAt(right) - 'A']++;
		int currentFrequency = dictionnary[s.charAt(right) - 'A'];
		maxFreq = Math.max(maxFreq, currentFrequency);

		if ((right - left + 1) - maxFreq > k) {
			dictionnary[s.charAt(left) - 'A']--;
			left++;
		}

		record = Math.max(record, right - left + 1);
		
	}

	return record;

}
                                                                                                                                    
}