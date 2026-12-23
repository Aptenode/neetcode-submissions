class Solution {


  /* 
  I'm instantly thinking of doing it with two pointers

   aaa
   abc
  
    Based on another challenge Longest palindromic substring, i think we can recycle the logic, using two pointers

    a  a  a
          ^
          LR
          L  R


    counter=6

    By using a main loop to make move the start point on the string
    And using a subloop, moving a left and right pointer 2 time:
        1. make start L at i
        1. make start R at i + 1

    Juste by using a counter we can do count the number of palindrom

    I can resolve this challenge in
    time: O(n^2) where n is the length of input string
    space: O(1) using only primitive value
  
  */

    
public int countSubstrings(String s) {
	int[] cache = new int[3];
	int counter = 0;	


	for(int i = 0; i < s.length(); i++) {
		counter += this.countPalindrome(s, i, i);
		counter += this.countPalindrome(s, i, i + 1);
	}

        return counter;
}

private int countPalindrome(String s, int left, int right) {
	int counter = 0;	

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		counter++;
        left--;
        right++;
	}

	return counter;
}
}
