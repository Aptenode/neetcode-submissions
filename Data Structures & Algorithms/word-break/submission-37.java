class Solution {

/*

time: O(n*m)
space: O(n)

"aa","a"


aaaa

["neet","code"]

n  e  e  t  c  o  d  e
            L
0  1  2  3  4  5  6  7

*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean wordBreak(String s, List<String> wordDict) {
	Boolean[] cache = new Boolean[s.length()];

	return this.dfs(s, 0, wordDict, cache);
}

/*

  a         aa
["coucou","neet","code"]
            ^
a  e  e  t  c  o  d  
L
0  1  2  3  4  5  6  7

t  .  .  .  t  .  .  .

*/

private boolean dfs(String s, int index, List<String> wordDict, Boolean[] cache) {
	if(index == s.length()) {
		return VALIDE;
	}
	
	if(cache[index] != null) {
		return cache[index];
	}

	for(String word : wordDict) {
		if(s.startsWith(word, index)) {
			cache[index] = this.dfs(s, index + word.length(), wordDict, cache);
			if(cache[index] == VALIDE) {
				return VALIDE;
			}	
		}

	}

	cache[index] = INVALIDE;
	return cache[index];

}

}
