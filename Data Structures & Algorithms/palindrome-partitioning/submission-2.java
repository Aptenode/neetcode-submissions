class Solution {
/*     
    time: O(n*2^n)
    space: O(n)

    aab
     ^
 
   ["a","a","b"]
   ["aa","b"]
    

*/
public List<List<String>> partition(String s) {
	List<List<String>> result = new ArrayList<>();
	
	dfs(s, 0, new ArrayList<>(), result);
	
	return result;	
}


/*
a  a  b
   ^
0  1  2
 
   sub["aa","b"]
   res[["a","a","b"],["aa","b"]]
*/

private void dfs(String s, int index, List<String> subset, List<List<String>> result) {
	if(index == s.length()) {
		result.add(new ArrayList<>(subset));
		return;
	}

	for(int i = index; i < s.length(); i++) {
		String current = s.substring(index, i + 1);
		if(isValidPalindrom(current)) {
			subset.add(current);
			dfs(s, i + 1, subset, result);
			subset.remove(subset.size() - 1);
		}
	}

}

/*
 aba
 L R
 012
*/

private boolean isValidPalindrom(String str) {
	int left = 0;
	int right = str.length() - 1;
	
	while(left <= right) {
		if(str.charAt(left) != str.charAt(right)) {
			return false;
		}		
		left++;
		right--;
	}	

	return true;
}

}
