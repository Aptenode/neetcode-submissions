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
public TreeNode invertTree(TreeNode root) {
	
	if (root == null) {
		return null;
	}

	// 1    3   2          7     6        5     4
	//[1] [1.2-1.1]     [1.2.2-1.2.1]  [1.1.2-1.1.1]
	// 1    2   2        3     3          3    3
	this.invertTree(root.right);
	this.invertTree(root.left);


	TreeNode tmp = root.right;
	root.right = root.left;
	root.left = tmp;

	return root;
}
}
