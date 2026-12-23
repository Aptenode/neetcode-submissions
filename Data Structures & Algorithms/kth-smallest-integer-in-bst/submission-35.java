/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

/*     
    time: O(n+k)
    space: O(H)



		
                  4
                 /  \ 
                3    5
               /
              2
             /
            1   

cache=[5,0]

*/
private final int COUNTER = 0;
private final int RESULT = 1;

public int kthSmallest(TreeNode root, int k) {
	int[] cache = {1,0};
	dfs(root, k, cache);

	return cache[RESULT];
}

private void dfs(TreeNode root, int k, int[] cache) {
	if(root == null) {
		return;
	}
	

	dfs(root.left, k, cache);


	if(cache[COUNTER]++ == k) {
		cache[RESULT] = root.val;
		return;
	}
		
	dfs(root.right, k, cache);
}
}










