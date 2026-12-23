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
public List<List<Integer>> levelOrder(TreeNode root) {
	if (root == null) {
		return new ArrayList();
	}

	Deque<TreeNode> deque = new ArrayDeque<>();
	List<List<Integer>> result = new ArrayList();
	deque.addLast(root);
	
// 1
// 	2
// 		4
// 		5
// 	3
// 		6
// 		7


//deque= {4,5,6,7}
//[[1],[2,3]]	//
	while(!deque.isEmpty()) {
		int dequeSize =  deque.size();
		List<Integer> levelNode = new ArrayList();
		
		for(int i = 0; i < dequeSize; i++) {
			TreeNode node = deque.removeFirst();
			levelNode.add(node.val);
			if (node.left != null) {
				deque.addLast(node.left);
			}
			if (node.right != null) {
				deque.addLast(node.right);
			}

		}

		result.add(levelNode);
	}
	

	return result;
}
}
