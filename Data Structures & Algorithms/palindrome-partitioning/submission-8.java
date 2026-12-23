class Solution {

/*     
    time: O(n*2^n)
    space: O(n)

 a  a  b
       se
 0  1  2
subset=[a,a,b]
res=[[]]

                /   \
                     a
                    / \
                       a
                        \ 
                         b

*/

public List<List<String>> partition(String s) {
	List<List<String>> result = new ArrayList<>();
	List<String> subset = new ArrayList<>();

	dfs(s, 0, subset, result);

	return result;
}

private void dfs(String s, int index, List<String> subset, List<List<String>> result) {
	if(index == s.length()) {
		result.add(new ArrayList<>(subset));
		return;
	}
	
	int start = index;
	for(int end = index; end < s.length(); end++) {
		String word = s.substring(start, end + 1); 
		if(isValidPalindrome(word)) {
			subset.add(word);
			dfs(s, end + 1, subset, result);
			subset.remove(subset.size() - 1);
		}	
	}
}

/*

      a
      LR
      a  a
      L  R
      a  a  b
      L     R
      a  b  a
      0  1  2
*/

private boolean isValidPalindrome(String word) {
	int left = 0;
	int right = word.length() - 1;

	while(left <= right) {
		if(word.charAt(left) != word.charAt(right)) {
			return false;
		}
		left++;
		right--;
	}
	return true;
}

}
