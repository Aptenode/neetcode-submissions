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
	if(root == null) {
		return null;
	}
	//1 -> 3 - 2 -> 5 - 4 --   7 -  6
	//A    A2  A1   A12 A11   A22   A21

	invertTree(root.right);
	invertTree(root.left);
	
	TreeNode tmp = root.right;
	root.right = root.left;
	root.left = tmp; 

	return root;
}
}
