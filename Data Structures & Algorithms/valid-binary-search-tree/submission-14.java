class Solution {

/*     
    time: O(N)
    space: O(H) 

Tree DFS

Left < node < Right

                 1
                / \
               2   3






*/

public boolean isValidBST(TreeNode root) {
	return dfs(root, Integer.MIN_VALUE, Integer.MAX_VALUE);    
}

private boolean dfs(TreeNode node, int min, int max) {
	if(node == null) {
		return true;
	}

	int current = node.val;

	if(current <= min || current >= max) {
		return false;
	} 

	return dfs(node.left, min, current) && dfs(node.right, current, max);
}

}

