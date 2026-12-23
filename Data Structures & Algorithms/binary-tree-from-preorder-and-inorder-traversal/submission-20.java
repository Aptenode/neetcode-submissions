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
preorder = [1,2,3,4], inorder = [2,1,3,4]

time : O(n) where n is the number of element in our ouput. i have to run through inorder input one time and preorder input once too.
space : O(n), O(h) the height of the tree that i'm going to construct. So the heigh of the tree is going to be the nb call in the call stack. Plus I create a map of size n, the number of node of my tree.
*/


public TreeNode buildTree(int[] preorder, int[] inorder) {
 	Map<Integer, Integer> coordinates = this.initCoordinates(inorder);
	int[] preorderIndex = new int[1];

	return this.generateTree(preorder, preorderIndex, coordinates, 0, inorder.length - 1);

   
}
/*
preorder = [1,2,3,4],
                  ^
inorder =  [2,1,3,4]
	   RL
            0 1 2 3


                      1
                     / \
                    2
*/

private TreeNode generateTree(int[] preorder, int[] preorderIndex, Map<Integer, Integer> coordinates, int left, int right) {
	if(left > right) {
		return null;
	}
	
	
	int nodeVal = preorder[preorderIndex[0]];
    preorderIndex[0]++;
	TreeNode node = new TreeNode(nodeVal);
	int mid = coordinates.get(nodeVal);
	
	node.left = this.generateTree(preorder, preorderIndex, coordinates, left, mid - 1);
	node.right = this.generateTree(preorder, preorderIndex, coordinates, mid + 1, right);	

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
