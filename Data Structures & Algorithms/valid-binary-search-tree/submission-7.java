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

	int min = -1001;
	int max = 1001;

	return this.isInTheRange(root, min, max);
}


// (1) | (2) - (3)
//        ^
// [-1001 - 1]

private boolean isInTheRange(TreeNode root, int min, int max) {
	if (root == null) {
		return true;
	}

	if (root.val <= min || root.val >= max) {
		return false;
	}


	if (!isInTheRange(root.left, min, root.val) || !isInTheRange(root.right,  root.val, max)) {
		return false;
	} 
	
	return true;
}
}