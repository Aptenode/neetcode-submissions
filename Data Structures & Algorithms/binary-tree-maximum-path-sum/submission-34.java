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



time: O(n)
space: O(n)

*/

private final int RECORD = 0;

public int maxPathSum(TreeNode root) {
	int[] cache = new int[1];
	cache[RECORD] = Integer.MIN_VALUE;

	this.dfs(root, cache);
	
	return 	cache[RECORD];
}


/*

record=40

              -15
            /      \
          10        20
                   /  \
                  15   5
                 /
                -5



*/


private int dfs(TreeNode node, int[] cache) {
	if(node == null) {
		return 0;
	}

	int left = Math.max(0,this.dfs(node.left, cache));
	int right =  Math.max(0,this.dfs(node.right, cache));

	cache[RECORD] = Math.max(cache[RECORD], left + right + node.val);

	return Math.max(left, right) + node.val;

}



}
