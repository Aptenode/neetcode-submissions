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

public int maxPathSum(TreeNode root) {
	int[] storage = new int[1];

	storage[0] = Integer.MIN_VALUE;
    int res = this.dfs(root, storage);
	return Math.max(storage[0], res);
}


// -15,
// 	10,
// 		null,
// 		null,
// 	20,
// 		15,
// 			-5
// 		5,



private int dfs(TreeNode root, int[] storage) {
	if (root == null) {
		return 0;
	}
	

	int left = Math.max(dfs(root.left, storage), 0);
	int right = Math.max(dfs(root.right, storage), 0);


	storage[0] = Math.max(storage[0], root.val + left + right);

	return (Math.max(left, right) + root.val);	
}
}


















