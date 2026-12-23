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


//time: O(logn) where n is the number of node of my tree, because it's a bst i'm running through worst case the end of the left or the right deepthest branch
//space: O(n) where O(h) is the height of the tree and in worst case i'm going to run until i reach a leaf, and so h is the height of the tree

//p=7 q=9

		// 5
        //        / \
        //       3   8
        //      /\   /\
        //     2  4 7  9

public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
	if(root.val < p.val &&  root.val < q.val ) {
		return this.lowestCommonAncestor(root.right, p, q);
	} else if(root.val > p.val && root.val > q.val) {
		return this.lowestCommonAncestor(root.left, p, q);
	} else {
		return root;
	}
}



}
