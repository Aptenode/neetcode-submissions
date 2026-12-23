class LRUCache {


/*

1 - Node

h <-> 1-1 <-> t


time: O(1)
space: O(1)

*/

private final class Node {
	int key = 0;
	int val = 0;
	Node prev;
	Node next;

	public Node(int key, int val) {
		this.key = key;
		this.val = val;
	}
}

Map<Integer, Node> map = new HashMap<>();
Node head = new Node(0,0);
Node tail = new Node(0,0);
int capacity = 0;

public LRUCache(int capacity) {
   	head.next = tail;
   	tail.prev = head;
	this.capacity = capacity;
}

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}
	Node node = map.get(key);
	removeNode(key);
	addNodeFirst(node.key, node.val);
  	return node.val;
}

public void put(int key, int value) {
	if(map.containsKey(key)) {
		removeNode(key);
	} 
	if(map.size() == capacity) {
		Node lru = tail.prev;
		removeNode(lru.key);
	}
	addNodeFirst(key, value);
}

private void removeNode(int key) {
	Node node = map.get(key);

	Node prev = node.prev;
	Node next = node.next;
	prev.next = next;
	next.prev = prev;

	map.remove(key);
}

private void addNodeFirst(int key, int value) {
	Node node = new Node(key, value);
	Node next = head.next;
	next.prev = node;
	node.next = next;
	node.prev = head;
	head.next = node;
	map.put(key, node);
}



}
