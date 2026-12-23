class Solution {
public int lengthOfLongestSubstring(String s) {
	if (s.length() < 1) {
		return 0;
	}


	Set<Character> checker = new HashSet<>();
	int record = 0;


	// z x y z x y z
	//   L   R
	//{x,y}
	//record=3
	//0 1 2 3 4 5 6

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char rightChar = s.charAt(right);
		
		while(!checker.add(rightChar)) {
			checker.remove(s.charAt(left));
			left++;
		}

		record = Math.max(record, right - left + 1);
	}

	return record;
}
}