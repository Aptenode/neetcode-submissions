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





int record = -1001;

public int maxPathSum(TreeNode root) {
	this.dfs(root);

	return record;
}




// -15
// 	10
// 		null
// 		null
// 	20
// 		15
// 			-5
// 			null
// 		5	
// 			null
// 			null

//record=40


private int dfs(TreeNode root) {
	if(root == null) {
		return 0;
	}

	int left = Math.max(0, dfs(root.left));
	int right = Math.max(0,dfs(root.right));

	
	record = Math.max(record, left + right + root.val);

	
	return Math.max(left, right) + root.val;
}



}


















