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

	int preorderIndex = 0;
	Map<Integer, Integer> storage = new HashMap<>();




//preo = 1,2,3,4
//ino= 2,1,3,4
//storage={2,0}{1,1}{3,2}{4,2}
public TreeNode buildTree(int[] preorder, int[] inorder) {
	
	for(int i = 0; i < inorder.length; i++) {
		storage.put(inorder[i], i);
	}

	return this.dfs(preorder, 0, inorder.length - 1);
	

}

//preo = 1,2,3,4
//             ^
//ino=   2  1  3  4
//             M LR 
//       0  1  2  3
//storage={2,0}{1,1}{3,2}{4,2}
//(1)
//   ->(2)
//   ->(3) 
//        ->null
//        ->(4)

private TreeNode dfs(int[] preorder, int left, int right) {
	if (left > right) {
		return null;
	}
	int nodeValue = preorder[preorderIndex++];
	TreeNode node = new TreeNode(nodeValue);
	int mid = storage.get(nodeValue);
	node.left = dfs(preorder, left, mid - 1);
	node.right = dfs(preorder, mid + 1, right);

	return node;
}
}
