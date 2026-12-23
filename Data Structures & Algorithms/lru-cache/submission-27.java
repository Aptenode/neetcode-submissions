class LRUCache {




/*


 h <-> 2 <-> 1 <-> t



*/

private int capacity = 0;
Node head = new Node(0,0);
Node tail = new Node(0,0);

Map<Integer, Node> map = new HashMap<>();

public LRUCache(int capacity) {
	this.capacity = capacity;
    	head.next = tail;
	tail.prev = head;
}

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}

	Node current = map.get(key);
	this.remove(current);
	this.addNodeFirst(current);

	return current.value;
}


/*
capa=1
  3-2
   h <-> 3-2 <-> t
[[3-2]]
*/


public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node current = map.get(key);
		current.value = value;
		this.remove(current);
		this.addNodeFirst(current);	
	} else {
		if(capacity == map.size()) {
			Node lru = tail.prev;
            map.remove(lru.key);
			this.remove(lru);
		}

		Node node = new Node(key, value);
		this.addNodeFirst(node);
		map.put(key, node);
	}
}

/*
   h <-> 1 <-> t
*/

void remove(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

/*
   h <-> 2 <->  1 <-> t
*/

void addNodeFirst(Node node) {
	node.next = head.next;
	head.next.prev = node;
	node.prev = head;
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
