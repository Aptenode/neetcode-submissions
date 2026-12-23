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


             1                     1
            / \                   / \
           2   3                 3   2


*/

public boolean isSameTree(TreeNode p, TreeNode q) {
	if(p == null && q == null) {
		return true;
	} else if(p == null || q == null || p.val != q.val) {
		return false;
	}

	boolean left = isSameTree(p.left, q.left);
	boolean right = isSameTree(p.right, q.right);

	return left && right;
}




}
