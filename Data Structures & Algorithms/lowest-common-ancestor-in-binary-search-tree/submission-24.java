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

I'm thinking of moving from the root tree by compairing its current value with the two other tree node values.
If the current value is superior strict than the p node and q node, we need to find a smallest value and so continuing the process by running through the left path. If its inferior we need to discover the right path. Else if the current node val is in the range, we can return the root val.


time: O(n) where n is the number of node in worst case we are going to run through all the tree's nodes. If we have an balance tree it would be O(log n) due to the fact that we are each time divide half of the tree to find the target.

space: O(n) we are going to have in worst case with an unbalance tree, the height of the tree as call in the call stack.

*/


/*
[5,3,8,1,4,7,9,null,2] p = 3, q = 4


                           5
                       /       \
                      3         8
                    /   \      /   \
                   1     4    7     9
                    \
                     2            
                   
*/

public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

	if(root.val > p.val && root.val > q.val) {
		return this.lowestCommonAncestor(root.left, p, q);
	} else if(root.val < p.val && root.val < q.val) {
		return this.lowestCommonAncestor(root.right, p, q);
	} 

    	return root;
}
}
