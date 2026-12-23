class Solution {
//time: O(n) where the n is the number of character of my input, i run though each of them only once.
//space: O(n), i'm storing all the character in maps 
public String minWindow(String s, String t) {

	Map<Character, Integer> dictonary = this.initDictionary(t);
	Map<Character, Integer> window = new HashMap<>();
	int have = 0;
	int need = t.length();
	int lengthRecord = Integer.MAX_VALUE;
	int leftPositionRecord = 0;
/*



have=3
need=3
lengthRecord=5
leftPositionRecord=2
XYZ
dic{X:1}{Y:1}{Z:1}
win{O:1}{U:0}{Z:1}{D:1}{Y:1}{X:1}{A:1}
//O U Z O D Y X A Z V
//          L     R
//0 1 2 3 4 5 6 7 8 9

*/
	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(dictonary.containsKey(cRight) && window.get(cRight) <= dictonary.get(cRight)) {
			have++;
		}

		while(have == need) {
			char cLeft = s.charAt(left);
			int currentLength = right - left + 1;
			if (Math.min(lengthRecord, currentLength) == currentLength) {
				lengthRecord = currentLength;
				leftPositionRecord = left;
			}
	
			window.put(cLeft, window.get(cLeft) - 1);
			if(dictonary.containsKey(cLeft) && window.get(cLeft) < dictonary.get(cLeft)) {
				have--;
			}
			left++;
		}
	
	}

	if(lengthRecord == Integer.MAX_VALUE) {
		return "";
	} else {
		return s.substring(leftPositionRecord, leftPositionRecord + lengthRecord);
	}

}

private Map<Character, Integer> initDictionary( String t) {
	Map<Character, Integer> dictonary = new HashMap<>();

	for(char c: t.toCharArray()) {
		dictonary.put(c, dictonary.getOrDefault(c, 0) + 1);
	}

	return dictonary;
}



}