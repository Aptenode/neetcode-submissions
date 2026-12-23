class Solution {
 public int lengthOfLongestSubstring(String s) {
        if (s.length() < 1) {
            return 0;
        }

        int left = 0;
	Set<Character> checker = new HashSet<>();
	int lengthRecord = 0;

	// z x y z x y z
	//   L   R
        for (int right = 0; right < s.length(); right++) {
		while(checker.contains(s.charAt(right))) {
			checker.remove(s.charAt(left));
			left++;	
		}
		checker.add(s.charAt(right));
		lengthRecord = Math.max(lengthRecord, right - left + 1);
        }

	return lengthRecord;

    }
}
