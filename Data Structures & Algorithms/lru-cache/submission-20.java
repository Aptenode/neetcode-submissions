class LRUCache {

/*
time: O(1)
space: O(1)
*/

private final class Node {
	public int key = 0;
	public int value = 0;

	public Node prev;
	public Node next;

	public Node(int key, int value) {
		this.key = key;
		this.value = value;
	}
}


private Node head = new Node(0,0);
private Node tail = new Node(0,0);
Map<Integer, Node> map = new HashMap<>();
int capacity = 0;


public LRUCache(int capacity) {
    this.capacity = capacity;
    head.next = tail;
	tail.prev = head;
}

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}

	Node node = map.get(key);
    this.removeNode(node);
	this.addNodeFirst(node);
	return node.value;
}


/*
       h <-> 3-3 <-> 2-2 <-> t
[{3-3},{2-2}]
capa=2
*/

public void put(int key, int value) {
	if(!map.containsKey(key)) {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			this.removeNode(lru);
			map.remove(lru.key);

		}
		Node node = new Node(key, value);
		addNodeFirst(node);
		map.put(key, node);
	} else {
		Node node = map.get(key);
        this.removeNode(node);
		addNodeFirst(node);
		node.value = value;
	}
}

/*
      h <-> 2-2 <-> 1-1 <-> t

*/


private void addNodeFirst(Node node) {
	node.next = head.next;
	head.next.prev = node;
	head.next = node;
	node.prev = head;
}

private void removeNode(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

}















