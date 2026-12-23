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

/*
                   3
                 /   \
                2     1
  
               
*/

public TreeNode invertTree(TreeNode root) {
	if(root == null) {
		return null;
	}

	TreeNode left = this.invertTree(root.left);
	TreeNode right = this.invertTree(root.right);

	root.left = right;
	root.right = left;
	
	return root;
}
}
