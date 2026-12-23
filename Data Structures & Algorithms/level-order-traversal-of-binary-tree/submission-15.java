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

	List<List<Integer>> result = new ArrayList();
	Deque<TreeNode> deque = new ArrayDeque<>();
	
	deque.addLast(root);
	
	// 1 | 2-3 | 4-5--6-7
	//              ^
	//d[5,6,7] // dsize = 4
	//  
	//[(1),(2,3),(4,5,6,7)]

	while(!deque.isEmpty()) {

		int dequeLength = deque.size();
		List<Integer> levelValues = new ArrayList();

		for(int i = 0; i < dequeLength; i++) {
			TreeNode node = deque.removeFirst();
			levelValues.add(node.val);
			TreeNode left = node.left;
			TreeNode right = node.right;

			if (left != null) {
				deque.addLast(left);
			}

			if (right!= null) {
				deque.addLast(right);
			}
			
		}

		result.add(levelValues);
	}

	return result;
}
}
