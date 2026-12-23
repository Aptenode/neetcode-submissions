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
    //time complexity, O(n) where I have to run through each node of the tree, so n is the number of node
    //space complexity, O(n), where n is equal of the height of the tree and so in worst case, if our tree look like a linkedlist we are going to have h X node, and so O(n) for an unbalance tree.

	int record = -1001;

	public int maxPathSum(TreeNode root) {
    		this.dfs(root);
		return record;
	}



// -15
//     10
//        null
//        null
//     20
//        15
//           -5
//        5
//record=40

	private int dfs(TreeNode root) {
		if (root == null) {
			return 0;
		}
		int left = Math.max(dfs(root.left), 0);		
		int right = Math.max(dfs(root.right), 0);		

		record = Math.max(record, root.val + left + right);
		
		return Math.max(left, right) + root.val;
	}
}


















