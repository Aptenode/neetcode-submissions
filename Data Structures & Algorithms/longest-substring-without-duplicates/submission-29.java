class Solution {
public int lengthOfLongestSubstring(String s) {
     

	Set<Character> uniquesChar = new HashSet<>();
	int record = 0;
	

	//z  x  y  y  z  x  y  z
	//            L     R
	//0  1  2  3  4  5  6  7
	//[y] //record=3
	
	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char rightChar = s.charAt(right);
		
		while(!uniquesChar.add(rightChar)) {
			char leftChar = s.charAt(left);
			uniquesChar.remove(leftChar);
			left++;
		}

		record = Math.max(record, right - left + 1);

	}

	return record;
}
}