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

                     1
                 /       \
                2         3
              /   \     /    \
             4     5   6      7

 deque =[,,,]
 curr  =[4567]
 res   =[[1],[2,3][4567]]

*/


public List<List<Integer>> levelOrder(TreeNode root) {
	List<List<Integer>> result = new ArrayList<>();

	if(root == null) {
		return result;
	}

	Deque<TreeNode> deque = new ArrayDeque<>();

	deque.addLast(root);

	while(!deque.isEmpty()) {

		int flag = deque.size();
		List<Integer> currentLevel = new ArrayList<>();

		for(int i = 0; i < flag; i++) {
			TreeNode node = deque.removeFirst();
			currentLevel.add(node.val);
			
			if(node.left != null) {
				deque.addLast(node.left);		
			}

			if(node.right != null) {
				deque.addLast(node.right);		
			}
 
		}

		result.add(currentLevel);
	}

	return result;
}
}


















