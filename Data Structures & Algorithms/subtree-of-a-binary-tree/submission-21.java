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

time: O(n)
space: O(n)
*/

/*
              1
            /   \
           2     3
          /
         5

              1
            /   \
           2     3

*/




public boolean isSubtree(TreeNode root, TreeNode subRoot) {
	if(sameTree(root, subRoot)) {
		return true;
	} else if(root == null) {
            return false;
    }
	
	return this.isSubtree(root.left, subRoot) || this.isSubtree(root.right, subRoot);

}


/*
              1
            /   \
           2     3
          /
         5

              1
            /   \
           2     3

*/



private boolean sameTree(TreeNode tree1, TreeNode tree2) {
	if(tree1 == null && tree2 == null) {
		return true;
	} else if(tree1 == null || tree2 == null || tree1.val != tree2.val) {
		return false;
	}

	return this.sameTree(tree1.left, tree2.left) && this.sameTree(tree1.right, tree2.right);
}

}
