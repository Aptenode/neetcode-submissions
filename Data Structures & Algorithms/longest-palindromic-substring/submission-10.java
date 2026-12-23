class Solution {

/*

a  b  a  b  d
^
LR 

cache[0,0,0]
      r L R

*/



public String longestPalindrome(String s) {
	int[] cache = new int[3];

	for(int i = 0; i < s.length(); i++) {
		this.searchPalindrom(s, i, i, cache);
		this.searchPalindrom(s, i, i + 1, cache);
	}

	if(cache[0] == 0) {
		return "";
	} else {
		return s.substring(cache[1], cache[2] + 1);
	}

}


/*

a  b  a  b  d
a  b  b  c
   ^
   L  R
0  1  2  3  4

cache[1,0,0]
      r L R

*/

private void searchPalindrom(String s, int left, int right, int[] cache) {
	
	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		int window = right - left + 1;
		
		//check we have a record
		if(window == Math.max(window, cache[0])) {
			cache[0] = window;
			cache[1] = left;
			cache[2] = right;
		}
        left--;
		right++;
	}
}



}