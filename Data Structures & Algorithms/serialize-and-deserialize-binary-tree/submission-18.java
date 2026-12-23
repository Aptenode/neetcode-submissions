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




// 1,
// 	2,
// 		null,
// 		null
// 	3,
// 		4
// 		,5

// str='1,2,N,N,3,4,N,N,5,N,N,'

public String serialize(TreeNode root) {
	StringBuilder str = new StringBuilder();
	this.serializeDfs(root, str);
	return str.toString();
}


private void serializeDfs(TreeNode root, StringBuilder str) {
	if (root == null) {
		str.append(NULL_VALUE).append(SEPARATOR);
		return;
	}

	str.append(String.valueOf(root.val)).append(SEPARATOR);	
	
	serializeDfs(root.left, str);
	serializeDfs(root.right, str);
}



// str='1,2,N,N,3,4,N,N,5,N,N,'


// [1,2,N,N,3,4,N,N,5,N,N] // storage=[0]


public TreeNode deserialize(String data) {
	String[] nodes = data.split(SEPARATOR);
	int[] storage = new int[1];
	
	return this.deserializeDfs(nodes, storage);

}


// [1,2,N,N,3,4,N,N,5,N,N] // storage=5 // index=4
//          ^
//  0 1 2 3 4 5 6 7 8 9 10 
//(1)
	// -> (2) 
	// 	-> null
	// 	-> null
	// ->
private TreeNode deserializeDfs(String[] nodes, int[] storage) {
	int index = storage[0]++;
	String rawNode = nodes[index];
	if (rawNode.equals(NULL_VALUE)) {
		return null;
	}

	TreeNode node = new TreeNode(Integer.valueOf(rawNode));

	node.left = deserializeDfs(nodes, storage);
	node.right = deserializeDfs(nodes, storage);

	return node;
}
}