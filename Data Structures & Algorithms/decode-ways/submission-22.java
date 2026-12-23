class Solution {




public int numDecodings(String s) {
	int[] cache = new int[s.length()];

	return this.dfs(s, 0, cache);    
}


/*
   12126  
     1   
   01234
  [1 1 1]
*/

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return 1;
	}	

	if(s.charAt(index) == '0') {
		return 0;
	}

	if(cache[index] != 0) {
		return cache[index];
	}

	int res = 0;

	if(index + 1 < s.length()) {
		int num = Integer.valueOf(s.substring(index, index + 2));
		if(num >= 10 && num <= 26) {
			res += this.dfs(s, index + 2, cache);
		}
	}	
	
	res += this.dfs(s, index + 1, cache);
	
	cache[index] = res;

	return res;
}

}