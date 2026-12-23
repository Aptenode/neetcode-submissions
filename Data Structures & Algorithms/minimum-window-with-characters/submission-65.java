class Solution {

/*

time:O(n^2+m)
space: O(1)

XYZ
012

[{X,1}{Y,1}{Z,1}]

O  U  Z  O  D  Y  X  A  Z  V
   L              R
0  1  2  3  4  5  6  7  8  9

[{O,1}{U,1}{Z,1}{D,1}{Y,1}{X,1}]

have=3
need=3


*/

public String minWindow(String s, String t) {
	int leftRecord = 0;
	int lengthRecord = Integer.MAX_VALUE;

	Map<Character, Integer> dico = this.initDico(t);
	Map<Character, Integer> window = new HashMap<>();


	int have = 0;
	int need = t.length();
	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(dico.containsKey(cRight) && window.get(cRight) <= dico.get(cRight)) {
			have++;
		}

		while(have == need) {
			int currentLength = right - left + 1;
			if(currentLength < lengthRecord) {
				leftRecord = left;
				lengthRecord = currentLength;
			}
			
			char cLeft = s.charAt(left);
			window.put(cLeft, window.get(cLeft) - 1);
			if(dico.containsKey(cLeft) && window.get(cLeft) < dico.get(cLeft)) {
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
  ^
012

[{X,1}{Y,1}{Z,1}]

*/

private Map<Character, Integer> initDico(String t) {
	Map<Character, Integer> dico = new HashMap<>();

	for(char c: t.toCharArray()) {
		dico.put(c, dico.getOrDefault(c, 0) + 1);		
	}

	return dico;
}

}
