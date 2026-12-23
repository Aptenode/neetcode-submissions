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
    space: O(N)

 preorder = [1,2,3,4], 
             ^
inorder = [2,1,3,4]
               M LR


*/

private int index = 0;

public TreeNode buildTree(int[] preorder, int[] inorder) {
	Map<Integer, Integer> coordinates = getCoordinateFromInorder(inorder);

	return dfs(preorder, 0, inorder.length - 1, coordinates);
}

/*
preorder= [1,2,3,4], 
               ^
inorder = [2,1,3,4]
	     R LM LR 	
           0 1 2 3


coordinates=[{2,0}{1,1}{3,2}{4,3}]


index=3;

                   1
               /       \
              2         3
                         \
                          4
*/


private TreeNode dfs(int[] preorder, int left, int right, Map<Integer, Integer> coordinates) {
	if(left > right) {
		return null;
	}

	int nodeValue = preorder[index++];
	TreeNode node = new TreeNode(nodeValue);
	
	int mid = coordinates.get(nodeValue);

	node.left = dfs(preorder, left, mid - 1, coordinates);
	node.right = dfs(preorder, mid + 1, right, coordinates);	

	return node;
}


private Map<Integer, Integer> getCoordinateFromInorder(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);
	}

	return coordinates;
}

}










