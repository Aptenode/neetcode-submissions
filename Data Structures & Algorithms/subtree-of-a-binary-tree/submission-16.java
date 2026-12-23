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


//time: O(n) where n is the number of node of my root input
//space: O(n) where O(h) is the height of my tree, and in worst case it look like a linked list so O(h) -> O(n)


// 1,
// 	2,
// 		4,
// 		5
// 	3,


// 2	4
// 	5

public boolean isSubtree(TreeNode root, TreeNode subRoot) {
	if (root == null && subRoot == null) {
		return true;
	}
	if (root == null) {
		return false;
	}

	if(root.val == subRoot.val && isSameTree(root, subRoot)) {
		return true;
	}

	return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
}



private boolean isSameTree(TreeNode tree1, TreeNode tree2) {
	if (tree1 == null && tree2 == null) {
		return true;
	} else if (tree1 == null || tree2 == null || tree1.val != tree2.val) {
		return false;
	}


	return isSameTree(tree1.left, tree2.left) && isSameTree(tree1.right, tree2.right); 
}


}
