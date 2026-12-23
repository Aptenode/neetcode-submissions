class Solution {

/*

I'm thinking doing it we two pointer, 
a  b  a  b  d
LR

I'm going to start to each letter of the input as a start point, and try to make move the left and right pointer to each letter from the left or the right, if there is any difference i stop the run and increase the start point. It's working when the string is odd, but the string is even, i have two start at the same time the same process but not making our two pointer start at the same start point and so rigth would be left + 1;

time: O(n^2), where n is the number of element of the input, that we are processing with two nested loop.
space: O(1), we are using only primitive value, so it's fix.

*/


private int record = 0;
private int leftRecord = 0;
private int rightRecord = 0;

public String longestPalindrome(String s) {
	if(s.length() == 1) {
		return s;
	}

	for(int i = 0; i < s.length(); i++) {
		this.checkValidPalindrom(s, i, i);
		this.checkValidPalindrom(s, i, i + 1);
	}

	return s.substring(leftRecord, rightRecord + 1);
}


/*

a  b  a  b  d
   ^
L     R
0  1  2  3  4

leftRecord=0
rightRecord=2
record=3
window=3

*/

private void checkValidPalindrom(String s, int left, int right) {

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		int window = right - left + 1;
		record = Math.max(record, window);
		if(record == window) {
			leftRecord = left;
			rightRecord = right;
		}
		left--;
		right++;
	}
}

}




















