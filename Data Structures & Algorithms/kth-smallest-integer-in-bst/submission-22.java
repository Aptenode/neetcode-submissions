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

time O(n)
space: O(n)


*/

private final int COUNTER = 0;
private final int SMALLEST_NUMBER = 1;
public int kthSmallest(TreeNode root, int k) {
	int[] cache = new int[2];
	
	cache[SMALLEST_NUMBER] = Integer.MIN_VALUE;

	this.dfs(root, k, cache);

	return cache[SMALLEST_NUMBER];
}


/*

                    4
                 /     \
                3       5
               / 
              2
k=4
[3,-232323432]
 

*/


private void dfs(TreeNode root, int k, int[] cache) {
	if(root == null) {
		return;
	}

	this.dfs(root.left, k, cache);
	
	cache[COUNTER]++;

	if(cache[COUNTER] == k) {
		cache[SMALLEST_NUMBER] = root.val;
		return;
	}
	
	this.dfs(root.right, k, cache);
}

}
