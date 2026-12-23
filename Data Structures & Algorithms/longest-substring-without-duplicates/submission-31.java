
class Solution {

/*

I'm thinking of using a Sliding window approach, with two pointeur and a Set<Character>, and so i'm going to make run our first pointer and if i can't insert in the set the value behind the first pointer i'm going to make move the second and remove value behind the index of the second until i can insert angain the char of the first index, and so with this strategy, i just have to store the record.	I

time: O(n) where n is the number of element of the input. I'm going to really process all element once with the main loop.
space: O(n) in worst case i'm gonna store the n elements in the set corresponding to the length of the input.
*/

/*
z  y  x  x  y  z  x  y  z
            L     R
0  1  2  3  4  5  6  7  8

[x,y,z,]
*/
public int lengthOfLongestSubstring(String s) {
	int record = 0;
	Set<Character> uniques = new HashSet<>();

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char currentChar = s.charAt(right);
		while(!uniques.add(currentChar)) {
			char staleChar = s.charAt(left);
			uniques.remove(staleChar);
			left++;
		}
	
		record = Math.max(record, right - left + 1);
	}

	return record;
}
}
