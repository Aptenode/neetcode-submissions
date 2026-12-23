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
public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Deque<Node> deque = new ArrayDeque<>();
	Map<Node, Node> clone = new HashMap<>();

	clone.put(node, new Node(node.val));
	deque.addLast(node);


	while(!deque.isEmpty()) {
		Node current = deque.removeFirst();

		for(Node edge: current.neighbors) {
			if(!clone.containsKey(edge)) {
				deque.addLast(edge);
				clone.put(edge, new Node(edge.val));
			}
			clone.get(current).neighbors.add(clone.get(edge));
		}
	}
    return clone.get(node);
}
}