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
    




//time complexity, O(n) where n is the number of nodes, in worst case.
//space complexity O(n) where n is the number of nodes, so my call stack is going goint to store n call function.

//k = 4
// 4
//   -> 3
//       -> 2
//       -> null
//   -> 5

//[0,5]

int[] storage = new int[2];
public int kthSmallest(TreeNode root, int k) {
	storage[0] = k;		
	this.dfs(root);
	return storage[1];
}



private void dfs(TreeNode root) {
	if (root == null) {
		return;
	}
	
	dfs(root.left);	

	storage[0]--;

	if (storage[0] == 0) {
		storage[1] = root.val;
	}


	dfs(root.right);
}

}