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


//time: O(n) where n is the number of node of my tree
//space: O(n) where O(h) is the height of my tree and so the height is the number of call in the call stack and O(h) = O(n)
public TreeNode invertTree(TreeNode root) {
	this.dfs(root);	
	return root;
}


// 	1 <-
//        / \
//     ->2   3
//      / \ / \ 
//   ->4  5 6  7



// 	1 <-
//        / \
//     ->3   2
//      / \ / \ 
//     7  6 5  4




public TreeNode dfs(TreeNode root) {
	if (root == null) {
		return null;
	}

	TreeNode left = this.dfs(root.left);
	TreeNode right = this.dfs(root.right);


	root.left = right;
	root.right = left;
    return root;
}
}
