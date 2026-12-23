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
space: O(h)


map=[{2,0}{1,1}{3,2}{4,3}]

[1,2,3,4], 
       ^
[2,1,3,4]
       LR
                         1
                       /   \
                      2     3
                             \
                              4
*/

private final int INDEX = 0;

public TreeNode buildTree(int[] preorder, int[] inorder) {
	int[] cache = new int[1];
	Map<Integer, Integer> coordinates = this.initCoordinates(inorder);

	return this.dfs(preorder, cache, 0, inorder.length - 1, coordinates);
}


/*

map=[{2,0}{1,1}{3,2}{4,3}]

[1,2,3,4], 
       ^
 0 1 2 3
[2,1,3,4]
       L 

                         1
                       /   \
                      2     3
                             \
                              4

*/

private TreeNode dfs(int[] preorder, int[] cache, int left, int right, Map<Integer, Integer> coordinates) {
	if(left > right) {
		return null;
	}

	int index = cache[INDEX]++;
	int nodeVal = preorder[index];
	int mid = coordinates.get(nodeVal);	

	TreeNode node = new TreeNode(nodeVal);
	

	node.left = this.dfs(preorder, cache, left, mid - 1, coordinates);
	node.right = this.dfs(preorder, cache, mid + 1, right, coordinates);


	return node;
}


private Map<Integer, Integer> initCoordinates(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);
	}

	return coordinates;
}

}










