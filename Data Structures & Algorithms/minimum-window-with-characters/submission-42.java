class Solution {
public String minWindow(String s, String t) {
	if(t.length() > s.length()) {
		return "";
	}

	Map<Character, Integer> dictionary = this.instanciateWindowMap(t);

	Map<Character, Integer> window = new HashMap<>();
	int have = 0;
	int need = t.length();
	int leftLocation = 0;
	int lengthRecord = Integer.MAX_VALUE;
	//O U Z O D Y X A Z V
	//L           R
    //0 1 2 3 4 5 6 7 8 9
    //win{O,2}{U,1}{Z,1}{D,1}{Y,1}{X,1}
    //dic{X,1}{Y,1}{Z,1}
	//X Y Z // have=3 //need=3 //leftLoc=0 //lengthRecord=1000000

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char rightChar = s.charAt(right);
		window.put(rightChar, window.getOrDefault(rightChar, 0) + 1);
		if (dictionary.containsKey(rightChar) && window.get(rightChar) <= dictionary.get(rightChar)) {
			have++;
		}
		while(have == need) {
			int currentLength = right - left + 1;
			if (Math.min(lengthRecord, currentLength) == currentLength) {
				lengthRecord = currentLength;
				leftLocation = left;
			}
			char leftChar = s.charAt(left);
			window.put(leftChar, window.get(leftChar) - 1);
			if (dictionary.containsKey(leftChar) && window.get(leftChar) < dictionary.get(leftChar)) {
				have--;
			}
			left++;

		}			

	}


	if (lengthRecord == Integer.MAX_VALUE) {
		return "";
	} else {
		return s.substring(leftLocation, leftLocation + lengthRecord);
	}

}


private Map<Character, Integer> instanciateWindowMap(String t) {
	Map<Character, Integer> dictionary = new HashMap<>();

	for(char c : t.toCharArray()) {
		dictionary.put(c, dictionary.getOrDefault(c, 0) + 1);
	}

	return dictionary;
}
}
