/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {



// 1 
// 	<-> 2 
// 		<-> 3 
// 			<-> 4 
// 				<-> 1..<-
// {[3]}
// [{(1, 1n)},{(2, 2n)},{(3, "n)}]

// 1n
// 	<-> 2n -> 3

public Node cloneGraph(Node node) {
    if(node == null) {
        return null;
    }


	Deque<Node> deque = new ArrayDeque<>();
	HashMap<Node, Node> clones = new HashMap<>();
	deque.addLast(node);
	clones.put(node, new Node(node.val));

	while(!deque.isEmpty()) {
		Node current = deque.removeFirst();
		for(Node neighbor : current.neighbors) {
			if(!clones.containsKey(neighbor)) {
				clones.put(neighbor, new Node(neighbor.val));
				deque.addLast(neighbor);
			}
			clones.get(current).neighbors.add(clones.get(neighbor));
		}
	}


	return clones.get(node);
}
}