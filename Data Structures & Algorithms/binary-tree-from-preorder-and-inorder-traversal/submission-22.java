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

time: O(n), where n is the number of nodes in the tree and so the length of the preorder or inorder input. We have to run through all the preorder one time to construct the tree.
space: 0(n), O(h) where h is height of the tree, in worst case if the tree look like a linked list, the height of the tree is going to be the nb of call in the call stack because we create it recursively.

*/


/*

[1,2,3,4], inorder = [2,1,3,4]
 ^





*/

public TreeNode buildTree(int[] preorder, int[] inorder) {

	int[] index = new int[1];
	Map<Integer, Integer> coordinates = this.getCoordinateFromInorderArray(inorder);

	return this.dfs(0, inorder.length - 1, coordinates, preorder, index);
    
}



/*

[1,2,3,4]
     ^

[2,1,3,4]
  

{2, 0} {1, 1} {3, 2}{4, 3}

index=2

                    1
                  /   \
                 2
                
*/


private TreeNode dfs(int left, int right, Map<Integer, Integer> coordinates, int[] preorder, int[] index) {
	if(left > right) {
		return null;
	}

	int nodeValue = preorder[index[0]++];
	
	TreeNode currentNode = new TreeNode(nodeValue);
	int mid = coordinates.get(nodeValue);
	
	currentNode.left = this.dfs(left, mid - 1, coordinates, preorder, index);
	currentNode.right= this.dfs(mid + 1, right, coordinates, preorder, index);
	
	return currentNode;
}


/*

2  1  3  4
   ^ 
0  1  2  3

{2, 0} {1, 1} {3, 2}{4, 3}



*/

private Map<Integer, Integer> getCoordinateFromInorderArray(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();


	
	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);		
	}

	return coordinates;

}


}





















