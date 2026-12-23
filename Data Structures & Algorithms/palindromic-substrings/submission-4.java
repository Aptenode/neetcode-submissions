class Solution {



/*

time: O(n^2), We are going to run through each char one time with a loop, and for each char run through each other one more time.
space: O(1) We are going to use only primitive variable.

   a  b  c
   a  a  a
   ^
   LR
   0  1  2
*/

public int countSubstrings(String s) {
	int counter = 0;

	for(int i = 0; i < s.length(); i++) {
		counter += this.countPalindrome(i, i, s);
		counter += this.countPalindrome(i, i + 1, s);
	}
	return counter;
}

/*
   a  b  c
   a  a  a
   ^
   L  R
   0  1  2

counter=5

*/
private int countPalindrome(int left, int right, String s) {
	int counter = 0;

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		counter++;
		left--;
		right++;
	}

	return counter;
}



}

