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
public boolean isSubtree(TreeNode root, TreeNode subRoot) {
	if (root == null && subRoot == null) {
		return true;
	} else if (root == null || subRoot == null) {
		return false;
	}

	if (root.val == subRoot.val && this.isSame(root, subRoot)) {
		return true;
	}
	boolean rightCheck = isSubtree(root.right, subRoot);
	boolean leftCheck = isSubtree(root.left, subRoot);

	if (rightCheck || leftCheck) {
		return true;
	}
	return false;
}


private boolean isSame(TreeNode tree1, TreeNode tree2) {

	if (tree1 == null && tree2 == null) {
		return true;
	} else if (tree1 == null || tree2 == null || tree1.val != tree2.val) {
		return false;
	}


	if (!isSame(tree1.left, tree2.left) || !isSame(tree1.right, tree2.right)) {
		return false;
	}

	return true;
}
}
