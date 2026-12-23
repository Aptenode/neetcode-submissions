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


// 1
// 	2
// 		null
// 		null	
// 	3
// 		4
// 		5

//1,2,N,N,3,4,N,N,5,N,N,
public String serialize(TreeNode root) {
	StringBuilder builder = new StringBuilder();

	this.dfsSerializer(root, builder);

	return builder.toString();
}




private void dfsSerializer(TreeNode root, StringBuilder builder) {
	if (root == null) {
		builder.append(NULL_VALUE).append(SEPARATOR);
        return;
	}
	

	int rootValue = root.val;
	builder.append(String.valueOf(rootValue)).append(SEPARATOR);

	this.dfsSerializer(root.left, builder);
	this.dfsSerializer(root.right, builder);
}

//1,2,N,N,3,4,N,N,5,N,N


public TreeNode deserialize(String data) {
	String[] rawNodes = data.split(SEPARATOR);
	int[] storage = new int[1];
	return this.dfsDeserialize(rawNodes, storage);
}

//1 2 N N 3 4 N N 5 N N //index=0
//^
//0 1 2 3 4 5 6 7 8 9 10

private TreeNode dfsDeserialize(String[] data, int[] storage) {
	int index = storage[0]++;

	if (data[index].equals(NULL_VALUE)) {
		return null;
	}

	int nodeValue = Integer.valueOf(data[index]);
	TreeNode node = new TreeNode(nodeValue);

	node.left = this.dfsDeserialize(data, storage);
	node.right = this.dfsDeserialize(data, storage);

	return node;
}




}