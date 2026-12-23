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

//[5,3,1,4,null,2], p = 3, q = 4
//


public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
	// [5,3,8,1,4,7,9,null,2], p = 3, q = 4
	//    ^
	while(root != null) {
		if (root.val < p.val && root.val < q.val) {
			root = root.right;
		} else if (root.val > p.val && root.val > q.val) {
			root = root.left;
		} else {
			return root;
		}
	}

	return null;

}
}
