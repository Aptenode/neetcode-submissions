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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        } else if (p == null || q == null || (p.val != q.val)) {
            return false;
        }

        boolean rightVal = isSameTree(p.right, q.right);
        boolean leftVal = isSameTree(p.left, q.left);

        if (rightVal && leftVal) {
            return true;
        }
        return false;
    }
}
