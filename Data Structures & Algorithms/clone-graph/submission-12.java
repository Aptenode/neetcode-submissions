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

	Map<Node, Node> clones = new HashMap<>();
	Deque<Node> deque = new ArrayDeque<>();

	clones.put(node, new Node(node.val));
	
	deque.addLast(node);


//     2
//    / \
//   1   3<-

//     2'
//    / \
//   1'  3' 

//[(3)]
//{1,1'}{2,2'}{3,3'}

	while(!deque.isEmpty()) {
		Node current = deque.removeFirst();
		for(Node neighbor : current.neighbors) {
			if(!clones.containsKey(neighbor)) {
				deque.addLast(neighbor);
				clones.put(neighbor, new Node(neighbor.val));
			}
			clones.get(current).neighbors.add(clones.get(neighbor));
		}
	
	}


	return clones.get(node);
}


}