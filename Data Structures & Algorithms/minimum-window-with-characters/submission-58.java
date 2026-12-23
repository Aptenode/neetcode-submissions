class Solution {

/*

time: O(n+m)
space: O(1)

O  U  Z  O  D  Y  X  A  Z  V  t =  XYZ
         L        R
0  1  2  3  4  5  6  7  8  9 

win={O,2}{U,1}{Z,1}{D,1}{Y,1}{X,1}
dico={X,1},{Y,1},{Z,1}
have=3
need=3

*/

public String minWindow(String s, String t) {
	if(s.length() < t.length()) {
		return "";
	}

	Map<Character, Integer> dico = this.initDictionnary(t);
	Map<Character, Integer> window = new HashMap<>();
	
	int have = 0;
	int need = t.length();
	int startRecord = 0;
	int lengthRecord = Integer.MAX_VALUE;

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(dico.containsKey(cRight) && window.get(cRight) <= dico.get(cRight)) {
			have++;
		}

		while(have == need) {
			int length = right - left + 1;
			lengthRecord = Math.min(lengthRecord, length);
			if(lengthRecord == length) {
				startRecord = left;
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

	return s.substring(startRecord, startRecord + lengthRecord);
}


private Map<Character, Integer> initDictionnary(String t) {
	Map<Character, Integer> dico = new HashMap<>();

	for(char c : t.toCharArray()) {
		dico.put(c, dico.getOrDefault(c, 0) + 1);
	}

	return dico;
}

}














