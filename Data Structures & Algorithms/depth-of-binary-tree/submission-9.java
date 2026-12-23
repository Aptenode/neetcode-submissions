class Solution {


/*

I'm thinking of running through the tree with inorder way, and so i'm gonna first run through children, chose the max and return the max + 1 for the current node.
I stop the recursion when i reach the end of a path.


time: O(n) where n is the number of node of the tree. We are going to run through them once.
space: O(n) where O(h) is the height of the tree we are in worst case to have the height of the tree as call in the call stack.


*/


/*

                      1
                   /     \
                  2      3
                /  \    /  \
               n    n  4    n
 

*/



public int maxDepth(TreeNode root) {
    	if(root == null) {
		return 0;
	}

	int left = this.maxDepth(root.left);
	int right = this.maxDepth(root.right);


	return 1 + Math.max(left, right);
}

}
