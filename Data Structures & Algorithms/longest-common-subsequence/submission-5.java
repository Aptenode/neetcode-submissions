class Solution {

/*

z  b  c
   i
a  b  c  d
   j

0  1  2  3



*/


private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int longestCommonSubsequence(String text1, String text2) {
    Integer[][] cache = new Integer[text1.length()][text2.length()];


	return this.dfs(text1, 0, text2, 0, cache);   
}


private int dfs(String text1, int index1, String text2, int index2, Integer[][] cache) {
	if(index1 == text1.length() || index2 == text2.length()) {
		return INVALIDE;
	}

    if(cache[index1][index2] != null) {
        return cache[index1][index2];
    }

	char c1 = text1.charAt(index1);
	char c2 = text2.charAt(index2);

	if(c1 == c2) {
        cache[index1][index2] = this.dfs(text1, index1 + 1, text2, index2 + 1, cache) + VALIDE;

		
	} else {
		int left = this.dfs(text1, index1 + 1, text2, index2, cache);
		int right = this.dfs(text1, index1, text2, index2  + 1, cache);
		cache[index1][index2] = Math.max(left, right);
	}
    return cache[index1][index2];
}



}