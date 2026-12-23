class Solution {

/*
time: O(n^2)
space: O(1)

    a   a   a   a
    L           R
    0   1   2   3

*/

private final int COUNTER = 0;

public int countSubstrings(String s) {
	int[] cache = new int[1];  


	for(int i = 0; i < s.length(); i++) {
		this.countPalindrom(s, i, i, cache);
		this.countPalindrom(s, i, i + 1, cache);
	}
	
	return cache[COUNTER];
}

/*
    a   a   a 
            LR
            L   R
    0   1   2 

counter=6

*/

private void countPalindrom(String s, int left, int right, int[] cache) {

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		cache[COUNTER]++;
		left--;
		right++;
	}
}
}
