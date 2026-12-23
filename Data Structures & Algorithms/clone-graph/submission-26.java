class Solution {

/*
I'm thinking of cloning the graph by using a Map<Node,Node> helping us to be statefull and avoid the infinit loop. So I'm going run through the first node, create the node if it's not existing and run through all the edges and do the same. If note existing i'm going to add it to the map. If already in the map i just need to return it.

time: O(V + E) where V is the number of Vertex and E the number of edges, and so for each vertex i'm going to run through all the edges.
space: O(V), where V is number of vertex corresponding of the number of call in the call stack, if in worst case the graph look like a linked list.

*/
public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Map<Node, Node> copies = new HashMap<>();

	
	return this.dfs(node, copies);
}


/*

1 <-> 2 <-> 3
            ^

1' <-> 2' <-> 3'

*/




private Node dfs(Node node, Map<Node, Node> copies) {
	if(copies.containsKey(node)) {
		return copies.get(node);
	}

	Node clone = new Node(node.val);
    copies.put(node, clone);

	for(Node edge: node.neighbors) {
		clone.neighbors.add(this.dfs(edge, copies));
	}


	return clone;
}


}