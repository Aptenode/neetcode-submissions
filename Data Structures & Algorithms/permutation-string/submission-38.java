class Solution {

/*     
    time: O(n+m)
    space: O(1)

s1 = "abc", s1Hash="1110000...00";

s2 = "l  e  c  a  b  e  e"
            L     R
      0  1  2  3  4  5  6
      
[111000000]

*/

public boolean checkInclusion(String s1, String s2) {
	int[] s1Freqs = getKeyHashFromStr(s1);

	int[] windowfreqs = new int[26];
	

	int left = 0;
	for(int right = 0; right < s2.length(); right++) {
		char cRight = s2.charAt(right);
		windowfreqs[cRight - 'a']++;

		if(Arrays.equals(windowfreqs, s1Freqs)) {
			return true;
		}

		if(right - left + 1 == s1.length()) {
			char cLeft = s2.charAt(left);
			windowfreqs[cLeft - 'a']--;
			left++;
		}
	}

	return false;
}

private int[] getKeyHashFromStr(String str) {
	int[] frequencies = new int[26];

	for(char c: str.toCharArray()) {
		frequencies[c - 'a']++;
	}

	return frequencies;
}
}
