class Solution {
public int lengthOfLongestSubstring(String s) {
	if (s.length() < 1) {
		return 0;
	}

	Set<Character> checker = new HashSet<>();
	int result = 0;
	
	// z x y z x y z
	//     L   R


	int left = 0;
	for(int right= 0; right < s.length(); right++) {
		while(!checker.add(s.charAt(right))) {
			checker.remove(s.charAt(left));
			left++;
		}
		result = Math.max(result, right - left + 1);
	}
	return result;
}
}
