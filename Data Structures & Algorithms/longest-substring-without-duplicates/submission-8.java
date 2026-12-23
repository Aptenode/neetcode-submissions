class Solution {


    public int lengthOfLongestSubstring(String s) {
        	if (s.length() < 1) {
			return 0;
        	}


		Set<Character> storage = new HashSet<>();
		int left = 0;
		int res = 0;
		

		// zxyzxyz
		for(int right = 0; right < s.length(); right++) {
			char c = s.charAt(right);
			while(storage.contains(c)) {
				storage.remove(s.charAt(left));
				left++;
			}
			storage.add(c);
			res = Math.max(res, right - left + 1);
		}

		return res;
}
}
