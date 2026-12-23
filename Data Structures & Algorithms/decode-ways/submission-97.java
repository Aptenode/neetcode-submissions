class Solution {

/*
time: O(n)
space: O(n)


      1  2  1  2
            ^
      0  1  2  3

     -1 -1 -1 -1 

      /    \
     1     12
    /\
   2  21
  /
 1




*/
private final int VALIDE = 1;
private final int INVALIDE = 0;

public int numDecodings(String s) {
    	if(s.length() == 1 && s.charAt(0) == '0') {
		return 0;
	}

	int[] cache = new int[s.length()];

	Arrays.fill(cache, -1);
	
	return this.dfs(s, 0, cache);
}

/*
      1  2  1  2
      ^  
      0  1  2  3

      5  3  2  1 

*/

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return VALIDE;
	}

	if(s.charAt(index) == '0') {
		return INVALIDE;
	}
	
	if(cache[index] != -1) {
		return cache[index];
	}

	int result = 0;

	if(index + 1 < s.length()) {
		int num = Integer.valueOf(s.substring(index, index + 2));
		if(num >= 10 && num <= 26) {
			result = this.dfs(s, index + 2, cache);
		}
		
	}

	result += this.dfs(s, index + 1, cache);

	cache[index] = result;

	return cache[index];	
}

}

















