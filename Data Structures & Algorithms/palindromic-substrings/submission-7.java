class Solution {

/*

I'm thinking of using two pointers, i'm gonna have a main loop that is going to define the start point. I'm gonna call try from that start point to move 2 pointers, left and right. If there are equal, i'm gonna continue Moving them for left to the left and for right to the right. With a counter i'm gonna counter the number of palindrom that i can found.


time: O(n^2) where n is the length of the input. I'm gonna run with the main loop to define the start point and with a nested loop run to move pointers and find all the palindrom. In worst case i'm gonna a run two time the strings.

space: O(1), i'm gonna use only primitive value so it's fixe.

*/

public int countSubstrings(String s) {

	int[] storage = new int[1];

	for(int i = 0; i < s.length(); i++) {
		this.countPalindroms(s, i, i, storage);
		this.countPalindroms(s, i, i + 1, storage);
	}

	return storage[0];
}

/*
aaa
 
    a   a   a
    L   R
        ^
    0   1   2

counter=3

*/

private void countPalindroms(String s, int left, int right, int[] storage) {
	
	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		storage[0]++;
		left--;
		right++;
	}
}


}