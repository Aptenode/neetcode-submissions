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

Map<Integer,Integer> coordinates = new HashMap<>();
int preIndex = 0;




//[1,2,3,4], inorder = [2,1,3,4]


// 1
// 	2
// 	3
// 		null
// 		4
//{2,0}{1,1}{3,2}{4,3}

public TreeNode buildTree(int[] preorder, int[] inorder) {
	
	this.initCoordinates(inorder);
	//{2,0}{1,1}{3,2}{4,3}

	return this.dfs(preorder, 0, inorder.length - 1);
}

private void initCoordinates(int[] inorder) {
	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);
	}
}

//1  2  3  4
//      ^
//2  1  3  4
//      M  LR
//0  1  2  3

// 1
// 	2
// 	3
// 		null
// 		4

//{2,0}{1,1}{3,2}{4,3}

private TreeNode dfs(int[] preorder, int left, int right) {
	if (left > right) {
		return null;
	}	

	int currentValue = preorder[preIndex++];
	TreeNode node = new TreeNode(currentValue);
	int mid = coordinates.get(currentValue);


	node.left = this.dfs(preorder, left, mid - 1);
	node.right = this.dfs(preorder, mid + 1, right);


	return node;
}

}
