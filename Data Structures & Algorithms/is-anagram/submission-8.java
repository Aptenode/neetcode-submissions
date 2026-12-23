class Solution {

/*


time: O(n)
space: O(1)

*/


/*

s=racecar 
   ^
t=carrace
   ^
  0123456


[0,0,-1,0,0,...,1,...,]

*/

public boolean isAnagram(String s, String t) {
    if(s.length() != t.length()) {
        return false;
    }

	int[] frequencies = new int[26];


	for(int i = 0; i < s.length(); i++) {
		frequencies[s.charAt(i) - 'a']++;
		frequencies[t.charAt(i) - 'a']--;
	}

	for(int freq : frequencies) {
		if(freq != 0) {
			return false;
		}
	}

	return true;
}
}
