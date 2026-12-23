class LRUCache {


/*

time: O(1)
space: O(1)

*/


int capacity = 0;

Node head = new Node(0,0);
Node tail = new Node(0,0);
Map<Integer, Node> map = new HashMap<>();


public LRUCache(int capacity) {
	this.capacity = capacity;
	head.next = tail;
	tail.prev = head;
}

/*

  
h  <-> 1-1 <-> 2-2 <-> t


*/

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}

	Node node = map.get(key);
	this.removeNode(node);
	this.addFirstNode(node);
    	return node.value;
}


/*

capa=2

<-> 3-4  
h <-> 2-4 <-> t


*/

public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node node = map.get(key);
		node.value = value;
		this.removeNode(node);
		this.addFirstNode(node);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			this.removeNode(lru);
			map.remove(lru.key);
		}
		Node node = new Node(key, value);
		this.addFirstNode(node);
		map.put(key, node);
	}
}


/*

h <-> 1-1 <-> t


*/

private void removeNode(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

/*

  <-> 2-2 <->
h             1-1 <-> t


*/

private void addFirstNode(Node node) {
	node.prev = head;
	node.next = head.next;
	head.next.prev = node;
	head.next = node;
}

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

}
