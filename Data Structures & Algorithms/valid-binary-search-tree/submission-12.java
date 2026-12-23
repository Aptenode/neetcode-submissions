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
                 2
              /     \
             1       3

[-Integer.MIN_VALUE ;  -Integer.MAX_VALUE]           

time: O(n)
space: O(n)


*/


private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean isValidBST(TreeNode root) {
	return this.dfs(root, Integer.MIN_VALUE, Integer.MAX_VALUE);    
}


/*
                 2
              /     \
             1       3

[-Integer.MIN_VALUE ;  -Integer.MAX_VALUE]           


*/

private boolean dfs(TreeNode node, int min, int max) {
	if(node == null) {
		return VALIDE;
	}

	if(node.val <= min || node.val >= max) {
		return INVALIDE;
	}

	boolean left = this.dfs(node.left, min, node.val);
	boolean right = this.dfs(node.right, node.val, max);

	return left && right;
}

}








