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



	



*/


/*
                  3
                /
               2
            /     \
           1       3  


               2
            /     \
           1       3

*/


public boolean isSubtree(TreeNode root, TreeNode subRoot) {
	if(root == null && subRoot == null) {
		return true;
	} else if(root == null || subRoot == null) {
		return false;
	}

	if(isSameTree(root, subRoot)) {
		return true;
	}

	return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
}


/*


               2
            /     \
           1       3  


               2
            /     \
           1       3

*/

private boolean isSameTree(TreeNode tree1, TreeNode tree2) {
	if(tree1 == null && tree2 == null) {
		return true;
	} else if(tree1 == null || tree2 == null || tree1.val != tree2.val) {
		return false;
	}

	return isSameTree(tree1.left, tree2.left) && isSameTree(tree1.right, tree2.right);
}

}




