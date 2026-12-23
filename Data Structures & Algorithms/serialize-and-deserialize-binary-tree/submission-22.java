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

public class Codec {

private final static String SEPARATOR = ",";
private final static String NULL_VALUE = "N";

public String serialize(TreeNode root) {
	StringBuilder builder = new StringBuilder();

	this.dfs(root, builder);

	return builder.toString();
}


// 1,
// 	2,
// 		null,
// 		null
// 	3,
// 		4
// 		5

private void dfs(TreeNode root, StringBuilder builder) {
	if (root == null) {
		builder.append(NULL_VALUE).append(SEPARATOR);
		return;
	}
	
	builder.append(root.val).append(SEPARATOR);

	this.dfs(root.left, builder);
	this.dfs(root.right, builder);
}


//1 2 N N 3 4 N N 5 N N // storage=5
//        ^
// 1
// 	2 
// 		null
// 		null
// 	3
public TreeNode deserialize(String data) {

	int[] storage = new int[1];
	String[] rawNodes = data.split(SEPARATOR);

	return this.dfs2(rawNodes, storage);

}

private TreeNode dfs2(String[] data, int[] storage) {
	int index = storage[0]++;
	
	if (data[index].equals(NULL_VALUE)) {
		return null;
	}

	TreeNode currentNode = new TreeNode(Integer.valueOf(data[index]));


	currentNode.left = this.dfs2(data, storage);
	currentNode.right = this.dfs2(data, storage);


	return currentNode;

}
}