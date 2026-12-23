class Solution {

/*
	I'm thinking of using recursivity and so using a postorder way to run through the tree. We are going to first get the left path and right, switch them an return the current node. With that we are going to be able to invert our binary tree.


                             1
                           /   \
                          2     3
                         /\     /\
                        4  5   6  7

time: O(V) i'm going to run through each node of the tree. And so we are using postorder run.

space: O(n) we are going to run recursively through the tree and so get in worst case (unbalance tree) the height of it as nb of call in the callstack. so O(h) => O(n).


*/


/*


                             1
                           /   \
                          2     3
                         /\     /\
                        4  5   6  7


                             1
                           /   \
                          3     2                         
                         /\     /\
                        7  6   5  4
*/

public TreeNode invertTree(TreeNode root) {
	if(root == null) {
		return null;
	}

	TreeNode left = this.invertTree(root.left);
	TreeNode right = this.invertTree(root.right);

	root.left = right;
	root.right = left;	

	return root;
}
}