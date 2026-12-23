class Solution {
public int lengthOfLongestSubstring(String s) {
    if (s.length() < 1) {
        return 0;
    }
	
	Set<Character> storage = new HashSet<>();
	// p  w  w  k  e  w
	// L     R
	// 0  1  2  3  4  5  6
	//{x:1}
    int record = 0;
	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);

		while (!storage.add(cRight)) {
			char cLeft = s.charAt(left);
			storage.remove(cLeft);
			left++;
		}

        record = Math.max(record, right - left + 1);
	}

	return record;
}
}