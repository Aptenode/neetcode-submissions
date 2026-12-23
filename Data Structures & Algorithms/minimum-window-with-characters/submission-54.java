class Solution {

/*

O  U  Z  O  D  Y  X  A  Z  V      XYZ
      L           R
0  1  2  3  4  5  6  7  8  9

need=3
have=3

leftLoc=3
lengthRecord=6


time: O(n + m)
space: O(1)

*/


/*

O  U  Z  O  D  Y  X  A  Z  V      XYZ    [{X,1}{Y,1}{Z,1}]
               L        R  
0  1  2  3  4  5  6  7  8  9
[{O,1},{U,0},{Z,1}{Y,1}{X,1}]


need=3
have=3
leftRecord=0
lengthRecord=7
*/

public String minWindow(String s, String t) {
	if(t.length() > s.length()) {
		return "";
	}
	
	Map<Character, Integer> frequencies = this.fixFrequencies(t);
	Map<Character, Integer> window = new HashMap<>();

	int leftRecord = 0;
	int lengthRecord = Integer.MAX_VALUE;
	int have = 0;
	int need = t.length();

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(frequencies.containsKey(cRight) && window.get(cRight) <= frequencies.get(cRight)) {
			have++;
		}

		while(have == need) {
			int currentLength = right - left + 1 ;
			lengthRecord = Math.min(lengthRecord, currentLength);
			if(lengthRecord == currentLength) {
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




	if(lengthRecord == Integer.MAX_VALUE) {
		return "";
	}
	
	return s.substring(leftRecord, leftRecord + lengthRecord);
}

/*

XYZ

[{X,1}{Y,1}{Z,1}]

*/

private Map<Character, Integer> fixFrequencies(String t) {
	Map<Character, Integer> frequencies = new HashMap<>();

	//tadeodd because of the O(n) space in JVM due to array needs.
	for(char c: t.toCharArray()) {
		frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
	}

	return frequencies;
}


}
