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
    storage[0] = k;

    this.dfs(root, storage);

	return storage[1];
}

private void dfs(TreeNode root, int[] storage) {
	if (root == null) {
		return;
	}

	dfs(root.left, storage);
	
	storage[0]--;
	if (storage[0] == 0) {
		storage[1] = root.val;
        return;
	}

	dfs(root.right, storage);	
}


}