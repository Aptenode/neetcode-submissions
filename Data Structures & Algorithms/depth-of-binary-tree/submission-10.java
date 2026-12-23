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
    space: O(N)

                    
                1          0
              /   \
             2     3       1
                    \
                     4


*/

public int maxDepth(TreeNode root) {
	if(root == null) {
		return 0;
	}

	int left = maxDepth(root.left);
	int right = maxDepth(root.right);

	return Math.max(left, right) + 1;
}
}







