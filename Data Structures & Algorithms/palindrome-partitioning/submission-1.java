class Solution {

/*     
    time: O(n*2^n)
    space: O(n)


a  a  b
      a
      s
0  1  2

["a","a","b"]
["aa", "b"]
[["a","a","b"]["aa", "b"]]

*/

public List<List<String>> partition(String s) {
	List<List<String>> result = new ArrayList<>();
	dfs(s, 0, new ArrayList<>(), result);
	return result;
}


/*
a  a  b
s
   e
0  1  2  3

current=["aa"]
res=[["a","a","b"]]
*/

private void dfs(String s, int start, List<String> current, List<List<String>> result) {
	if(start == s.length()) {
		result.add(new ArrayList<>(current));
		return;
	}

	for(int end= start; end < s.length(); end++) {
		String str = s.substring(start, end + 1);
		if(isValidPalindrom(str)) {
			current.add(str);
			dfs(s, end + 1, current, result);
			current.remove(current.size() - 1);
		}
	}	
}

/*
         a
         LR
         0  1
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
