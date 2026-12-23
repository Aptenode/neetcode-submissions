class Solution {
public int lengthOfLongestSubstring(String s) {
	if (s.length() < 1) {
		return 0;
	}
	
	
	int record = 0;
	Set<Character> uniques = new HashSet<>();
	int left = 0;
	//z  x  x  y  z  x  y  z
	//             L        R
	//0  1  2  3  4  5  6  7
	//record=2
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		
		while(!uniques.add(cRight)) {
			uniques.remove(s.charAt(left));
			left++;
		}

		record = Math.max(record, right - left + 1);

	}

	return record;
}
}