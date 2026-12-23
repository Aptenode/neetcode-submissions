class Solution {


    public int lengthOfLongestSubstring(String s) {
	if (s.length() < 1) {
		return 0;
	} 
	// abcdc
	int left = 0;
	int res = 0;
	Set<Character> checker = new HashSet<>();
	for (int right = 0; right < s.length(); right++) {
		while(checker.contains(s.charAt(right))) {
			checker.remove(s.charAt(left));
			left++;
		}
		checker.add(s.charAt(right));
		res = Math.max(res, right - left + 1);
	}
	return res;
}
}
