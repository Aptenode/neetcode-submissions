class Solution {

/*

I'm thinking of using a sliding window. And an array of int[26] to catch the frequencies. I'm gonna keep track of the heighest frequency cross so far. and each time I have to find if we have enough replacement charactere and try to find a new length record. I'm gonna check the current Windows size is - the max frequent >= k. If not we have to reduce the size of the window.

A  A  A  B  A  B  B
L        R
maxfreq=3

rigth - left + maxFreq 


time: O(n) we are going to run through all the input once.
space: O(1) We are going to use primitive variable and an array of fixe number, 26.

*/


/*
          A  A  A  B  A  B  B
          X  Y  Y  X
          L     R
          0  1  2  3  4  5  6

maxfreq=1
lengthRecord=1
frequencies=[1,1,0,...]
*/


public int characterReplacement(String s, int k) {
	int[] frequencies = new int[26];
	
	int maxFreq = 0;
	int lengthRecord = 0;

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		frequencies[cRight - 'A']++;
		maxFreq = Math.max(maxFreq, frequencies[cRight - 'A']);

		if(right - left + 1 - maxFreq > k) {
			char cLeft = s.charAt(left);
			frequencies[cLeft - 'A']--;
			left++;
		}
		lengthRecord = Math.max(lengthRecord, right - left + 1);

	}

	return lengthRecord;
}
}