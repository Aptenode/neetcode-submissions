class Solution {


/*
I'm thinking of using a sliding window approach. And so with two map, one for the t input and one for the current window on the s input, i'm going to store the frequency of each letter. and so with two variable i'm going to know how many letter i have and how many i need. So with that i'm going to be able to resize the window dépends on our need.


time: O(n+m) where n is the length of the t input and m the length of the s input. And so we are running through them one time. We are going to use substring than in worst case is O(m) because we are going to return the all string. so  O(n+m) +  O(m) =>  O(n+m)
space: O(1) we are using map than in worst case can store the length of both input t and s, but it's fixe map due two the usage of only Uppercase char. Aside we use primitive value.


O  U  Z  O  D  Y  X  A  Z  V
LR

XYZ
^

have = 3
need = 3

dicto[{X,1},{Y,1},{Z,1}]
window[{O,1},{U,0},{Z,0},{D,1},{Y,1},{X,1},{A,1}]
*/

public String minWindow(String s, String t) {
	int have = 0;
	int need = t.length();
	int lengthRecord = Integer.MAX_VALUE;
	int leftRecordIndex = 0;

	Map<Character, Integer> dico = this.initDictionaryMap(t);
	Map<Character, Integer> window = new HashMap<>();
	
	int left = 0;	
	for(int right = 0; right < s.length(); right++) {
		char cRight = s.charAt(right);
		window.put(cRight, window.getOrDefault(cRight, 0) + 1);
		if(dico.containsKey(cRight) && window.get(cRight) <= dico.get(cRight)) {
			have++;
		}

		while(have == need) {
			int currentLength = right - left + 1;
			if(Math.min(currentLength, lengthRecord) == currentLength) {
				leftRecordIndex = left;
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

	return s.substring(leftRecordIndex, leftRecordIndex + lengthRecord);
}

private Map<Character, Integer> initDictionaryMap(String t) {
	Map<Character, Integer> dico = new HashMap<>();
	
	//tradeoff: using toCharArray() instead charAt(), but more maintainable even if it's more memory expensive
	
	for(char c: t.toCharArray()) {
		dico.put(c, dico.getOrDefault(c, 0) + 1);
	}

	return dico;
}


}






















