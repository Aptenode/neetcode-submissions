class Solution {
public String minWindow(String s, String t) {
	if (t.length() > s.length()) {
		return "";
	}
	
	Map<Character, Integer> referent = new HashMap<>();
	Map<Character, Integer> window = new HashMap<>();
	int need = t.length();
	int have = 0;
	int pointerOfRecord = 0;
	int lengthRecord = Integer.MAX_VALUE;

	//O U Z O D Y X A Z V
	//LR
	//X Y Z

	for (char c : t.toCharArray()) {
		referent.put(c, referent.getOrDefault(c, 0) + 1);
	}
	
	int left = 0;
	for(int right= 0; right < s.length(); right++) {
		int occurenceOfCRight = window.getOrDefault(s.charAt(right), 0) + 1;
		window.put(s.charAt(right), occurenceOfCRight);
		if (referent.containsKey(s.charAt(right)) && occurenceOfCRight <= referent.get(s.charAt(right))  ) {
			have++;
		}
		while (have == need) {
			int currentLength = right - left + 1;
			if (Math.min(currentLength, lengthRecord) == currentLength) {
				lengthRecord = currentLength;
				pointerOfRecord = left;
			}
			window.put(s.charAt(left), window.getOrDefault(s.charAt(left), 0) - 1);
			if (referent.containsKey(s.charAt(left)) && window.getOrDefault(s.charAt(left), 0) < referent.get(s.charAt(left))) {
				have--;
			}
			left++;
		}
	}

	if (lengthRecord == Integer.MAX_VALUE) {
		return "";
	} else if (pointerOfRecord + lengthRecord + 1 > s.length()) {
		return s.substring(pointerOfRecord);
	}

	return s.substring(pointerOfRecord, pointerOfRecord + lengthRecord);
}
}
