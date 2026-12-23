class Solution {

/*
time: O(n), where n is the length of both input s1 and s2. I'm going to use two int[26], and two pointer, and so compare each time both array, but because it's fixe array it doesn't count so it's still O(n)
space: O(1), i'm only using fix int[26] and primitive variable, so it's fixe.


*/



/*

"abc"
 ^
dico=[1,1,1,...,0]
d  c  a  b  e  e
   L     R
0  1  2  3  4  5
win=[1,1,1,0,...0]



*/

public boolean checkInclusion(String s1, String s2) {
	if(s1.length() > s2.length()) {
		return false;
	}

	int[] dictionary = this.initDictionary(s1);
	int[] window = new int[26];

	int left = 0;
	for(int right = 0; right < s2.length(); right++) {
		window[s2.charAt(right) - 'a']++;

		while(right - left + 1 > s1.length()) {
			window[s2.charAt(left) - 'a']--;
			left++;
		}	
		if(Arrays.equals(dictionary, window)) {
			return true;
		}
	
	}

	return false;
}


private int[] initDictionary(String s1) {
	int[] dictionary = new int[26];

	for(int i = 0; i < s1.length(); i++) {
		dictionary[s1.charAt(i) - 'a']++;
	}
	return dictionary;
}

}
