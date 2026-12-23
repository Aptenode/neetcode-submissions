class LRUCache {

/*     
    time: O()
    space: O()


capacity=2

Map<Integer, Node>

      h  <-> 1 <-> 3 <-> t
*/

int capacity = 0;
Node head = new Node();
Node tail = new Node();
Map<Integer, Node> map = new HashMap<>();

public LRUCache(int capacity) {
	this.capacity = capacity;
	head.next = tail;
	tail.prev = head;
}


/*     
    time: O(1)
    space: O(1)
*/
public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}
	
	Node current = map.get(key);
	remove(current);
	addNodeFirst(current);
	return current.value;
}

/*     
    time: O(1)
    space: O(1)

	 h <-> 4-4 <-> 3-3 <-> t
*/
public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node current = map.get(key);
		current.value = value;
		remove(current);
		addNodeFirst(current);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			remove(lru);
			map.remove(lru.key);
		}
		Node node = new Node(key, value);
		map.put(key, node);
		addNodeFirst(node);
	}
}


/*
     3
 h  <-> 1 <-> t
              ^

*/
private void remove(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

private void addNodeFirst(Node node) {
	node.next = head.next;
	node.prev = head;
	
	head.next.prev = node;
	head.next = node;	
}


private final class Node {
	int key = 0;
	int value = 0;
	Node prev;
	Node next;

	public Node() {
	}

	public Node(int key, int value) {
		this.key = key;
		this.value = value;
	}
}
}
