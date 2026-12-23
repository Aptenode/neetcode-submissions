class Solution {

/*     
    time: O(n^2)
    space: O(n)
*/
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> subset = new ArrayList<>();

        dfs(s, 0, subset, result);
        return result;

    }

/*
    a  a  b
    s  e
    0  1  2

index=0

sub=[""]
res=[["a","a","b"]["aa"]]
*/

    private void dfs(String s, int index, List<String> subset, List<List<String>> result) {
        if(index == s.length()) {
            result.add(new ArrayList<>(subset));
        }

        for(int i = index; i < s.length(); i++) {
            String current = s.substring(index, i + 1);
            if(isValidPalindrome(current)) {
                subset.add(current);
                dfs(s, i + 1, subset, result);
                subset.remove(subset.size() - 1);
            } 
        }
    }

/*
aaa
 LR
aba
 LR
ab
LR

*/

    private boolean isValidPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left <= right) {
            if(s.charAt(left) != s.charAt(right)) { 
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
