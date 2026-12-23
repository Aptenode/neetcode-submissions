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
//time:O(n), n corresponding of the number of nodes
//space:O(n), n corresponding of the number of nodes and so the number of recursive call in the call stack


public boolean isValidBST(TreeNode root) {

	return this.dfs(root, -1001, 1001);
}

// 2 [-1001, 1001]
// 	1 [-1001, 2]
// 	3 [2, 1001]

private boolean dfs(TreeNode root, int min, int max) {
	if (root == null) {
		return true;
	}

	if (root.val <= min || root.val >= max) {
		return false;
	}


	return (dfs(root.left, min, root.val) && dfs(root.right, root.val, max));
}
}