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

    int[] record = new int[] {-1001};
    
    this.dfs(root, record);

	return record[0];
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


private int dfs(TreeNode root, int[] record) {
	if(root == null) {
		return 0;
	}

	int left = Math.max(0, dfs(root.left, record));
	int right = Math.max(0,dfs(root.right, record));

	
	record[0] = Math.max(record[0], left + right + root.val);

	
	return Math.max(left, right) + root.val;
}



}


















