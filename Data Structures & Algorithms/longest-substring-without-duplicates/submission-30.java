class Solution {


//time: O(n) where n is the length of the input and we run on each char once
//space: O(n) we are using a Set, that in worst case, can store all the charactere if the input

public int lengthOfLongestSubstring(String s) {
	if(s.length() < 1) {
		return 0;
	}

	//z x y y x y z
	//      L R
	//0 1 2 3 4 5 6
	//record=3
	//[y]


	int record = 0;
	Set<Character> uniques = new HashSet<>();

	int left = 0;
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