class Solution {

/*

    z  x  y  z  x  y  z
    L        R
    0  1  2  3  4  5  6

time: O(n)
space: O(1)

*/


/*

z  x  y  z  a  b  x  y  z
   L           R
0  1  2  3  4  5  6

[x,y,z,a,]
record=4

*/

public int lengthOfLongestSubstring(String s) {
	if(s == null || s.length() < 1) {
		return 0;
	}

	Set<Character> visited = new HashSet<>();
	int lengthRecord = 0; 

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		while(!visited.add(cRight)) {
			char cLeft = s.charAt(left);
			visited.remove(cLeft);
			left++;
		} 
		lengthRecord = Math.max(lengthRecord, right - left + 1);
	}

	return lengthRecord;
}
}
