class Solution {

/*

i'm thinking of running through each node of the original graph. Using a map of nodes, i'm going to create the copy of each existing nodes and connecting each other.

time: O(V + E): where V is the number of vertex, and E the number of edges, and so i'm going to run through each vertex and their edges.
space: O(V): I'm going to story all the vertex from the input and their copy
*/


public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Map<Node,Node> register = new HashMap<>();
	

	return this.dfs(node, register);
}

/*
1<->2<->3
        ^
[1,1'][2,2'][3,3']

1'->
3' <->2'<-> 1'
3' ->
*/

private Node dfs(Node node, Map<Node,Node> register) {
	if(register.containsKey(node)) {
		return register.get(node);
	}

	
	Node clone = new Node(node.val);

	register.put(node, clone);

	for(Node edge: node.neighbors) {
		clone.neighbors.add(this.dfs(edge, register));
	}
	
	return clone;
}
}














