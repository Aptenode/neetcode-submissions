class Solution {
public String minWindow(String s, String t) {
	if (t.length() > s.length()) {
		return "";
	}
	Map<Character, Integer> referent = new HashMap<>();
	Map<Character, Integer> window = new HashMap<>();
	int have = 0;
	int need = t.length();
	
	int beginingOfString = 0;
	int lengthRecord = Integer.MAX_VALUE;

	//"OUZODYXAZV", t = "XYZ"
	//{X,1}, {Y,1}, {Z,1}
	for(char c : t.toCharArray()) {
		referent.put(c, referent.getOrDefault(c, 0) + 1);
	}

	// O U Z O D Y X A Z V // XYZ
	//             L     R
	// 0 1 2 3 4 5 6 7 8 9
	// r=5 : l=4

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char rChar = s.charAt(right);
		window.put(rChar, window.getOrDefault(rChar, 0) + 1);
		if (referent.containsKey(rChar) && window.get(rChar) <= referent.get(rChar) ) {
			have++;
		}

		while(have == need) {
			int currentLength = right - left + 1;
			lengthRecord = Math.min(currentLength, lengthRecord);
			if (lengthRecord == currentLength) {
				beginingOfString = left;
			}
			char leftChar = s.charAt(left);
			window.put(leftChar, window.get(leftChar) - 1);
			if (referent.containsKey(leftChar) && window.get(leftChar) < referent.get(leftChar)) {
				have--;
			}
			left++;
		}
	}


	if (lengthRecord == Integer.MAX_VALUE) {
		return "";
	} else {
		return s.substring(beginingOfString, beginingOfString + lengthRecord);
	}
	
}
}
