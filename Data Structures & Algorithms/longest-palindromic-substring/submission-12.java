class Solution {
/*


time: O(n^2) i'm going to have a for each element to again to all the other element one time. the equivalent to nested loop
space: O(1), i going to use only primitive variable

 a  b  a  b  d
 ^
 LR
 0  1  2  3  4


*/


private int record = 0;
private int leftPosition = 0;
private int rightPosition = 0;


public String longestPalindrome(String s) {

	for(int i = 0; i < s.length(); i++) {
		this.checkPalindrome(i, i, s);
		this.checkPalindrome(i, i + 1, s);
	}

	return s.substring(leftPosition, rightPosition + 1);
	    
}

/*
 a
 ^
 LR
 0  1  2  3  4
leftL=0
rightL=2

*/


private void checkPalindrome(int left, int right, String s) {


	while(left >= 0 && right < s.length() &&  s.charAt(left) == s.charAt(right)) {
		int window = right - left + 1;
		record = Math.max(record, window);
		if(record == window) {
			leftPosition = left;
			rightPosition = right;
		}
		left--;
		right++;
		
	}

}



}
