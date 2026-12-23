class Solution {

/*
time: O(n+m)
space: O(1)

"XYZ"
freq=[{X,1}{Y,1}{Z,1}]

"O  U  Z  O  D  Y  X  A  Z  V", t =XYZ
       L                 R
 
 0  1  2  3  4  5  6  7  8  9

have=2
need=3
lentgh=5
left=2
win=[{,}]
*/

public String minWindow(String s, String t) {
	Map<Character, Integer> frequencies = this.initFrequencies(t);
	Map<Character, Integer> window = new HashMap<>();

	int have = 0;
	int need = t.length();
	int lenghtRecord = Integer.MAX_VALUE;
	int leftRecord = 0;

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(frequencies.containsKey(cRight) && window.get(cRight) <= frequencies.get(cRight)) {
			have++;
		}

		while(have == need) {
			int currentLength = right - left + 1;
			lenghtRecord = Math.min(lenghtRecord, currentLength);
			if(currentLength == lenghtRecord) {
				leftRecord = left;
			}
			char cLeft = s.charAt(left);

            window.put(cLeft, window.get(cLeft) - 1);
			if(frequencies.containsKey(cLeft) && window.get(cLeft) < frequencies.get(cLeft)) {
				have--;
			}
			left++;			
		}
	}

	if(lenghtRecord == Integer.MAX_VALUE) {
		return "";
	}

	return s.substring(leftRecord, leftRecord + lenghtRecord);
}


/*

"XYZ"
 ^
freq=[{X,1}{Y,1}{Z,1}]

*/


private Map<Character, Integer> initFrequencies(String t) {
	Map<Character, Integer> frequencies = new HashMap<>();

	for(char c: t.toCharArray()) {
		frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
	}

	return frequencies;
}

}
