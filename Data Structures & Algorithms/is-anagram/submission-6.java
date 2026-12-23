class Solution {


/*

time: O(n), where O(s+t) where s is the length of the input s, and t the length of input t. I'm going to run through each char of the input once.
space: O(1), because we only have lowercase, i'm going to use a fixe array of int of 26 size. So it's fixe.

*/


/*
abc
  ^
cab
  ^

[0,0,0,....,0]

*/
public boolean isAnagram(String s, String t) {
	if(s.length() != t.length()) {
		return false;
	}

	int[] dictionary = new int[26];

	for(int i = 0; i < s.length(); i++) {
		dictionary[s.charAt(i) - 'a']++;
		dictionary[t.charAt(i) - 'a']--;		
	}

	for(int current : dictionary) {
		if(current != 0) {
			return false;
		}
	}

	return true;
}
}