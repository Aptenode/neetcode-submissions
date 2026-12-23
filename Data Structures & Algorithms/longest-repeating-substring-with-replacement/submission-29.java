

class Solution {

/*     
    time: O(n)
    space: O(1)
 

k=1
max=4
record=5;
  A  A  A  B  A  B  B
     L           R
  0  1  2  3  4  5  6

freq=[4,2,0,0,0...]
 
*/

public int characterReplacement(String s, int k) {
    	if(s.length() == 0) {
		return 0;
	}

	int[] frequencies = new int[26];
	int maxFreq = 0;
	int left = 0;
	int lengthRecord = 0;
	for(int right = 0; right < s.length(); right++) {
		char charToDigest = s.charAt(right);
		frequencies[charToDigest - 'A']++;
		maxFreq = Math.max(maxFreq, frequencies[charToDigest - 'A']);
		
		int winSize = right - left + 1;
		if(winSize - maxFreq > k) {
			char charToEvict = s.charAt(left);
			frequencies[charToEvict - 'A']--;
			left++;
		}
		lengthRecord = Math.max(lengthRecord, right - left + 1);
		
	}

	return lengthRecord;

}
}
