
class Solution {


/*
I'm thinking of using a Map<Node, Node> to copy the graphe. With recursivity i'm gonna check if the node is present in the map. If it is i'm gonna stop the path by returning the node. After i'm gonna create the copy and add it to the map and after we are going to loop on the Neighbors, and each time recursively call the fonction on each neighbord, and add as result of the function the node as neighbor of the current copy. and so by doing we can copy the whole and avoiding the cycle.

time: O(V + E), where V is the number of Vertex and E the number of edges, we are going to run through all of them once.
space: O(V + E) in worst case we are going to have the height / deepth of the graph as call in the call stack so it's O(V) but most important we are going to store in a map each node and its Neighbors so its going to have the size of the input so O(V+E)



1 <-> 2 <-> 3
      ^
1'<-> 2'  <->3'

[1,1'][2,2']
*/

public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Map<Node, Node> copies = new HashMap<>();

	return this.dfs(node, copies);
}


private Node dfs(Node node, Map<Node, Node> copies) {
	if(copies.containsKey(node)) {
		return copies.get(node);
	}

	Node copy = new Node(node.val);
	
	copies.put(node, copy);

	for(Node edge: node.neighbors) {
		copy.neighbors.add(this.dfs(edge, copies));
	}

	return copy;
}

}
