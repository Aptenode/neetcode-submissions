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
    public int kthSmallest(TreeNode root, int k) {

	int[] storage = new int[2];
	this.dfs(root, k, storage);

	return storage[1];
}



/*
k=4
storage[4,5]

	         4
                / \
               3   5
              /
             2
*/


private void dfs(TreeNode root, int k, int[] storage) {
	if(root == null || storage[0] >= k) {
		return;
	}

	this.dfs(root.left, k, storage);
	
	storage[0]++;
	if(storage[0] == k) {
		storage[1] = root.val;
        return;
	}
	
	this.dfs(root.right, k, storage);
}
}