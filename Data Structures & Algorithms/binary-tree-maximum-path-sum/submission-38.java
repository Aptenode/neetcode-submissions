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


public int maxPathSum(TreeNode root) {
	int[] maxDiameter = new int[] {Integer.MIN_VALUE};
	int maxPath = dfs(root, maxDiameter);

	return Math.max(maxPath, maxDiameter[0]);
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

private int dfs(TreeNode root, int[] maxDiameter) {
	if(root == null) {
		return 0;
	}

	int left = Math.max(dfs(root.left, maxDiameter), 0);
	int right = Math.max(dfs(root.right, maxDiameter), 0);	
	
	maxDiameter[0] = Math.max(maxDiameter[0], root.val + left + right);

	return root.val + Math.max(left, right);
}
}






