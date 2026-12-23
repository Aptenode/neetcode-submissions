class LRUCache {

/*


time: O(1)
space: O(1) for auxiliary space, O(n)

*/


private final class Node {
	int key = 0;
	int value = 0;
	Node prev;
	Node next;

	public Node(int key, int value) {
		this.key = key;
		this.value = value;
	}
}

int capacity = 0;
Node head = new Node(0, 0);
Node tail = new Node(0, 0);
Map<Integer, Node> map = new HashMap<>();

public LRUCache(int capacity) {
	this.capacity = capacity;
	head.next = tail;
	tail.prev = head;
}


/*    
h <-> 1-1 <->  3-3 <-> t


[{3}{1}]
*/

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}

	Node node = map.get(key);
	this.remove(node);
	this.addNodeFirst(node);

	return node.value;
}

public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node node = map.get(key);
		node.value = value;
		this.remove(node);
		this.addNodeFirst(node);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			this.remove(lru);
			map.remove(lru.key);
		}

		Node node = new Node(key, value);
		map.put(key, node);
		this.addNodeFirst(node);
	}
}


/*
     h <-> 3-3  <-> t

*/
private void remove(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

/*    
h <-> 3-3 <-> 1-1 <-> t

*/

private void addNodeFirst(Node node) {
	node.next = head.next;
	node.prev = head;
	head.next.prev = node;
	head.next = node;
}


}
