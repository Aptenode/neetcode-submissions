class Solution {

/*
time: O(n^2)
space: O(1)


a  b  a  b  d
LR

leftRecord=0
lengthRecord=0

0  1  2  3  4



*/

private final int LEFT_RECORD = 0;
private final int LENGTH_RECORD = 1;

public String longestPalindrome(String s) {
    	int[] cache = new int[2];
	
	for(int i = 0; i < s.length(); i++) {
		this.validePalindrom(s, i, i, cache);
		this.validePalindrom(s, i, i + 1, cache);
	}

	
	return s.substring(cache[LEFT_RECORD], cache[LEFT_RECORD] + cache[LENGTH_RECORD]);
}

/*

  a  b  a  b  d
     L     R
     L  R

  0  1  2  3  4

leftRecord=0
lengthRecord=3

*/



private void validePalindrom(String s, int left, int right, int[] cache) {

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		int currentLength = right - left + 1;
		cache[LENGTH_RECORD] = Math.max(cache[LENGTH_RECORD], currentLength);
		if(currentLength == cache[LENGTH_RECORD]) {
			cache[LEFT_RECORD] = left;
		}
		left--;
		right++;
	}
}

}
















