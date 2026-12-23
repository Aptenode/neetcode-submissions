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
    time: O(k)
    space: O(k) if tree look like a linked list

             Left < Node < Right

Inorder run

                 4
              /     \
             3       5
	        /
           2

4

counter=4
*/

private int counter = 0;
private int result = -1;
public int kthSmallest(TreeNode root, int k) {
	dfs(root, k);
	return result;
}

private void dfs(TreeNode root, int k) {
	if(root == null || counter == k) {
		return;
	}
	
	// left
	dfs(root.left, k);

	
	// node
    counter++;
    if(counter == k) {
        result = root.val;
        return;
    }

	// right
	dfs(root.right, k);

}


}
