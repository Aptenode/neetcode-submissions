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

time: O(n) where n is the number of nodes in the tree. We have to run through all the tree, and visit each node of it.
space: O(n), O(h) is the height of the tree, in worst case we are going to have the height of the tree un the call stack because of recursivity.


                    -15
                   /   \
                  10    20
                        / \
                       15  5
                      /
                     -5





*/

private int record = Integer.MIN_VALUE;


public int maxPathSum(TreeNode root) {

	this.dfs(root);

	return record;
}


/*
                    -15
                   /   \
                  10    20
                        / \
                       15  5
                      /
                     -5

record:10

*/


private int dfs(TreeNode root) {
	if(root == null) {
		return 0;
	}

	int left = Math.max(0, this.dfs(root.left));
	int right = Math.max(0,this.dfs(root.right));

	record = Math.max(record, root.val + left + right);

	return Math.max(left, right) + root.val;
}
}
