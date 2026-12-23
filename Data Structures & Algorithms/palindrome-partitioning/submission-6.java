class Solution {

/*     
    time: O(n*2^n)
    space: O(n)

a  a  b
se
0  1  2

["a","a","b"]
["aa","b"]
[["a","a","b"]]
*/

public List<List<String>> partition(String s) {
 	List<List<String>> result = new ArrayList<>();

	dfs(s, 0, new ArrayList<>(), result);

	return result;
}

/*
a  a  b
s  e
0  1  2

[,]

*/

private void dfs(String s, int index, List<String> subset, List<List<String>> result) {
	if(index == s.length()) {
		result.add(new ArrayList(subset));
	}

	for(int i = index; i < s.length(); i++) {
		String current = s.substring(index, i + 1);
		if(isPalindrome(current)) {
			subset.add(current);
			dfs(s, i + 1, subset, result);
			subset.remove(subset.size() - 1);
		}
	}
}

/*
aba
 LR


*/

private boolean isPalindrome(String current) {
	int left = 0;
	int right = current.length() - 1;

	while(left <= right) {
		if(current.charAt(left) != current.charAt(right)) {
			return false;
		}
		left++;
		right--;
	}

	return true;
}

}
