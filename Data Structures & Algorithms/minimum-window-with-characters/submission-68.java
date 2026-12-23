class Solution {


/*     
    time: O(n+m)
    space: O(1)

	XYZ
	
dico=[{X,1}{Y,1}{Z,1}]

       U  Z  O  D  Y  X  A  Z  V
                   L        R 

win=[{X,1}{Y,1}{Z,1}]

need=3
have=3

left=0
length=6

*/


public String minWindow(String s, String t) {
	Map<Character, Integer> dicoFrequencies = getDicoFrequencies(t);
	Map<Character, Integer> windowfrequencies = new HashMap<>();
	
	int have = 0;
	int need = t.length();
	int leftRecord = 0;
	int lengthRecord = Integer.MAX_VALUE;

	int left = 0;
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		windowfrequencies.put(cRight, windowfrequencies.getOrDefault(cRight, 0) + 1);
		if(dicoFrequencies.containsKey(cRight) && windowfrequencies.get(cRight) <= dicoFrequencies.get(cRight)) {
			have++;
		}

    /*
    A
    ADF
    */

		while(have == need) {
			int windowSize = right - left + 1;
			lengthRecord = Math.min(lengthRecord, windowSize);
			if(lengthRecord == windowSize) {
				leftRecord = left;
			}
			char cLeft = s.charAt(left);
			windowfrequencies.put(cLeft, windowfrequencies.get(cLeft) - 1);
			if(dicoFrequencies.containsKey(cLeft) && windowfrequencies.get(cLeft) < dicoFrequencies.get(cLeft)) {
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

private Map<Character, Integer> getDicoFrequencies(String t) {
	Map<Character, Integer> frequencies = new HashMap<>();

	for(char c : t.toCharArray()) {
		frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);	
	}

	return frequencies;
}

}
