class Solution {

/*
I'm thinking of running with post order tree. First i'm gonna check if the current node val si > than p and q val, so i'm gonna dive on the left path. If it's < i'm gonna dive on the right path. If it's neither of the two path that mean we can return the current node.

time: O(n) where n is the number of node in worst case in an unbalance tree i'm gonna run through all of it. For an blance tree it's going to be O(logn).
space: O(n) O(h) is the height of the tree, and so by recursivity we are going to have O(h) as call in the call stack.

*/


/*

7-9
                               5
                            /     \
                           3       8
                         /   \   /   \
                        1    4  7     9
                         \ 
                          2
*/


public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

	if(root.val > p.val && root.val > q.val) {
		return this.lowestCommonAncestor(root.left, p, q);
	} else if (root.val < p.val && root.val < q.val) {
		return this.lowestCommonAncestor(root.right, p, q);
	}

    	return root;
}
}	