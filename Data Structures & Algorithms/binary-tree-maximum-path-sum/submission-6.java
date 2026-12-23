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
    
    
    int record = -1001;
    
    public int maxPathSum(TreeNode root) {
        return Math.max(this.getRecord(root), record);
    }

    private int getRecord(TreeNode root) {
        if (root == null) {
            return 0;
        }


        int left = Math.max(getRecord(root.left), 0);
        int right = Math.max(getRecord(root.right), 0);

        record = Math.max(record, left + right + root.val);

        return Math.max(left, right) + root.val;
    }
}


















