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
    //1 | 2 - 3
    //^
    public boolean isValidBST(TreeNode root) {
        return isInTheRange(root, Integer.MIN_VALUE,  Integer.MAX_VALUE);
    }

    private boolean isInTheRange(TreeNode root, int min, int max) {
        if (root == null) {
            return true;
        }
        if (root.val <= min || root.val >= max) {
            return false;

        }
        
        if (!isInTheRange(root.left, min, root.val) || !isInTheRange(root.right, root.val, max)) {
            return false;
        }

        return true;
    }

}



// public boolean isValidBST(TreeNode root) {
//         if (root == null) {
//             return true;
//         }

//         if ((root.left != null && root.left.val >= root.val) 
//                 || 
//             (root.right != null && root.right.val <= root.val)) {
//             return false;
//         }

//         if (!isValidBST(root.left) || !isValidBST(root.right)) {
//             return false;
//         }

//        return true;
//     }