class Solution {


    public int lengthOfLongestSubstring(String s) {
	if (s.length() < 1) {
		return 0;
	}

	Set<Character> checker = new HashSet<>();
	int res = 0;	
	int left = 0;

	// z x y z x y z
	//     L     R
	for(int right = 0; right < s.length(); right++) {
		char c = s.charAt(right);
		while(!checker.add(c)) {
			checker.remove(s.charAt(left));
			left++;
		}
		res = Math.max(res, right - left + 1);
	}
	return res;
}
}
