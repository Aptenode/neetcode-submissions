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
space:O(n)

                     5            p = 1 q = 2
                   /   \
                  3     8
                 / \   / \
                2   4 7   9
               /
              1    
*/

public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
 	if(root.val < p.val && root.val < q.val ) {
		return this.lowestCommonAncestor(root.right, p, q);
	} else if(root.val > p.val && root.val > q.val ) {
		return this.lowestCommonAncestor(root.left, p, q);
	}

	return root;
}
}

















