class Solution {

/*

I'm thinking of using two pointers. And so we have to change the start point each time and try to find a new record. To handle odd/even we have for each lap from the main loop two start at i for left and right pointer, and have an other process starting at left index and right index+1. The core algo, is to check if left and right are not out of scope. And when we are going to have record, i can just save the pointers location. At the end we can just substring the record, from left record to right record.


time: O(n^2) where n is the length of the s input. We are going to run one time all char with the main loop to define the start point. And a second time with a nested loop to move the pointers.
space: O(n) where n is the length of the string. We are going to use substring to return the substring from the record pointers. without that i would have been O(1) because we are going to use only primitive variable.

*/

private int leftRecord= 0;
private int lengthRecord=0;


/*

  a  b  a  b  d
     LR
       ^
  0  1  2  3  4

leftRecord=0
lengthRecord=3

*/


public String longestPalindrome(String s) {
    
	for(int i = 0; i < s.length(); i++) {
		this.findPalindrom(s, i, i);
		this.findPalindrom(s, i, i + 1);
	
	}
	return s.substring(leftRecord, leftRecord + lengthRecord);
}


private void findPalindrom(String s, int left, int right) {

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		int currentLength = right - left + 1;
		if(Math.max(lengthRecord, currentLength) == currentLength) {
			leftRecord = left;
			lengthRecord = currentLength;
		}
		left--;
		right++;
	}

}

}






