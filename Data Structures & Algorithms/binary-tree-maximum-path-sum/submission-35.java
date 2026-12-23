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
    time: O(N)
    space: O(H)



         	-15
              /      \
            10        20
                     /   \
                    15    5
                   /
                  -5
 
*/

private int maxDiameter = Integer.MIN_VALUE;

public int maxPathSum(TreeNode root) {
	int maxPath = dfs(root);

	return Math.max(maxPath, maxDiameter);
}

/*
         	-15
              /      \
            10        20
                     /   \
                    15    5
                   /
                  -5

maxPath=
globalMax=40

*/

private int dfs(TreeNode root) {
	if(root == null) {
		return 0;
	}

	int left = Math.max(dfs(root.left), 0);
	int right = Math.max(dfs(root.right), 0);	
	
	maxDiameter = Math.max(maxDiameter, root.val + left + right);

	return root.val + Math.max(left, right);
}
}






