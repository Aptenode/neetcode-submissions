class Solution {

//time:O(n) where n is the number of nodes of the tree, and so i have to run through each of them to control the BST
//space: O(n), O(h) is the height of the tree and in worst case if bst is unbalanced is going to be like a linked list and so O(h) => O(n)

public boolean isValidBST(TreeNode root) {
	int minimum = Integer.MIN_VALUE;
	int maximum = Integer.MAX_VALUE;

	return this.dfs(root, minimum, maximum);
}


/*
2,1,3
-10000
+10000
	2
       / \
      1   3

*/


private boolean dfs(TreeNode root, int min, int max) {
	if(root == null) {
		return true;
	}
	if(root.val <= min || root.val >= max) {
		return false;
	}

	
	boolean left = this.dfs(root.left, min, root.val);
	boolean right = this.dfs(root.right, root.val, max);

	return left && right;
}

}