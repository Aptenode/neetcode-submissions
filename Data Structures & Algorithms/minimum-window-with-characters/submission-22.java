class Solution {
public String minWindow(String s, String t) {
	if(t.length() > s.length()) {
		return "";
	}   

	Map<Character, Integer> referent = new HashMap<>();
	Map<Character, Integer> window = new HashMap<>();
	int have = 0;
	int need = t.length();
	int leftPointerRecord= 0;
	int minLengthRecord = Integer.MAX_VALUE;
	for(char c : t.toCharArray()) {
		referent.put(c, referent.getOrDefault(c, 0) + 1);
	}
	// O U Z O D Y X A Z V
	//     L           R
	// X Y Z 

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		int cRightOccurency = window.getOrDefault(cRight, 0) + 1;
		window.put(cRight , cRightOccurency);
		if (referent.containsKey(cRight) && cRightOccurency <= referent.get(cRight)) {
			have++;
		}

		while(have == need) {
			if (right - left + 1 < minLengthRecord) {
				leftPointerRecord = left;
				minLengthRecord = right - left + 1;
			}
			char cLeft = s.charAt(left);
			int cLeftOccurency = window.get(cLeft) - 1;
			window.put(cLeft, cLeftOccurency);
			if(referent.containsKey(cLeft) &&  cLeftOccurency < referent.get(cLeft)) {
				have--;
			}
			left++;
		}
	}

	if (minLengthRecord == Integer.MAX_VALUE) {
		return "";
	} else if (leftPointerRecord + minLengthRecord > s.length()) {
		return s.substring(leftPointerRecord);
	} else {
		return s.substring(leftPointerRecord, leftPointerRecord + minLengthRecord);
	}





}
}
