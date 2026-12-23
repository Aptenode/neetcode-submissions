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

/*

              1
           /     \
          2       3
                /   \
               4     5
 

1,2,N,N,3,4,N,N,5,N,N

1,2,N,N,3,4,N,N,5,N,N
          ^

             1
           /   \
          2     3
              /   \
             4     5

serialize time: O(n)
          space: O(n)


deserialize time: O(n)
            space: O(n)
*/

private final String SEPARATOR = ";";
private final String END = "N";


// Encodes a tree to a single string.
public String serialize(TreeNode root) {
	StringBuilder builder = new StringBuilder();
	this.serializeDfs(root, builder);
	return builder.toString();
}


/*


             1
           /   \
          2     3
              /   \
             4     5

"1;2;N;N;3;4;N;N;5;N;N;"

*/

private void serializeDfs(TreeNode root, StringBuilder builder) {
	if(root == null) {
		builder.append(END);
		builder.append(SEPARATOR);
        return;
	}

	builder.append(Integer.valueOf(root.val));
	builder.append(SEPARATOR);

	this.serializeDfs(root.left, builder);
	this.serializeDfs(root.right, builder);
}


// Decodes your encoded data to tree.
public TreeNode deserialize(String data) {
	int[] cache = new int[1];
	
	String[] nodes = data.split(SEPARATOR);
	
	return this.deserializeDfs(nodes, cache);
}

/*
"1;2;N;N;3;4;N;N;5;N;N;"


"1","2","N","N","3","4","N","N","5","N","N"
                     ^
 0   1   2   3   4   5   6   7   8   9  10
cache=5

                1
               / \      
              2
              
*/

private TreeNode deserializeDfs(String[] nodes, int[] cache) {
	int index = cache[0]++;
	String current = nodes[index];
	
	if(END.equals(current)) {
		return null;
	}

	TreeNode node = new TreeNode(Integer.valueOf(current));
	
	node.left = this.deserializeDfs(nodes, cache);
	node.right = this.deserializeDfs(nodes, cache);

	return node;
}



}










