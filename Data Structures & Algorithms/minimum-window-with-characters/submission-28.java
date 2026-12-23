class Solution {
public String minWindow(String s, String t) {
    	if (t.length() > s.length()) {
        	return "";
    	}
	
	Map<Character, Integer> referent = new HashMap<>();
	Map<Character, Integer> window = new HashMap<>();
	int need = t.length();
	int have = 0;
	int minLengthRecord = Integer.MAX_VALUE;
	int lastLeftLocation = 0;
	for(char c: t.toCharArray()) {
		referent.put(c, referent.getOrDefault(c, 0) + 1);
	}
	// O U Z O D Y X A Z // XYZ
	//           L     R
    //           5 4
	int left = 0;
	for (int right = 0; right < s.length(); right++) {
		char rChar = s.charAt(right);
		window.put(rChar, window.getOrDefault(rChar, 0) + 1);
		if (referent.containsKey(rChar) && window.get(rChar) <= referent.get(rChar) ) {
			have++;
		}

		while(have == need) {
			int currentLength =  right - left + 1;
			minLengthRecord = Math.min(minLengthRecord, currentLength);
			if (minLengthRecord == currentLength) {
				lastLeftLocation = left;
			}
			
			char lChar = s.charAt(left);
			window.put(lChar, window.get(lChar) - 1);
			if (referent.containsKey(lChar) && window.get(lChar) < referent.get(lChar)) {
				have--;
			}
			left++;
		}
	}
	
	if (minLengthRecord == Integer.MAX_VALUE) {
		return "";
	} else if (lastLeftLocation + minLengthRecord > s.length()) {
		return s.substring(lastLeftLocation);
	} else {
		return s.substring(lastLeftLocation, lastLeftLocation + minLengthRecord);
	}
}
}
