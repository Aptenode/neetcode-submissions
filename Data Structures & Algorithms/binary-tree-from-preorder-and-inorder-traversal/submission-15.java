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

[{1,0}, {3,1}{4,2}]

preorder = [1,2,3,4],  
              ^
            0 1 2 3
inorder =  [2,1,3,4]
              ^

i = 0


            1
          /   \
      null     3
                \
                 4

time: O(n) where we have to run through all the element of preorder input and so all elements of inorder input once. And we construct the tree during the run.
space: O(n), O(h) the height of the tree, in the worst case we have in the call stask the size of the tree + we are going to use a Map of n element to store the coordinate. 

*/

public TreeNode buildTree(int[] preorder, int[] inorder) {

	Map<Integer, Integer> coordinates = this.initInorderCoordinates(inorder);
	int[] preorderIndex = new int[] {0};
	
	return this.constructTree(0, inorder.length - 1, preorderIndex, preorder, coordinates);

}

private TreeNode constructTree(int left, int right, int[] preorderIndex, int[] preorder, Map<Integer, Integer> coordinates) {
	
	if(left > right) {
		return null;
	}

	int nodeValue = preorder[preorderIndex[0]];
    preorderIndex[0]++;
	TreeNode current = new TreeNode(nodeValue);

	int mid = coordinates.get(nodeValue);
	
	current.left = this.constructTree(left, mid - 1, preorderIndex, preorder, coordinates);
	current.right = this.constructTree(mid + 1, right, preorderIndex, preorder, coordinates);
	
	
	return current;

}


private Map<Integer, Integer> initInorderCoordinates(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);
	}

	return coordinates;
}

}

