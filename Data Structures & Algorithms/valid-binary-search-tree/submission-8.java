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
public boolean isValidBST(TreeNode root) {
	return this.isInTheRange(root, -1001, 1001);
}



//(2)
//   -> 1
//   -> 3

private boolean isInTheRange(TreeNode root, int min, int max) {
	if (root == null) {
		return true;
	} else if (root.val <= min || root.val >= max) {
		return false;
	}

	return isInTheRange(root.left, min, root.val) && isInTheRange(root.right, root.val, max);
}
}