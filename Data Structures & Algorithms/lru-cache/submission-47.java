class LRUCache {

/*     
    time: O(1)
    space: O(1)


h-t

map=[]

*/


private Map<Integer, Node> map = new HashMap<>();

private Node head = new Node();
private Node tail = new Node();
private int capacity = 0;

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
		
	remove(node);
	addNodeFirst(node);

	return node.value;    
}

public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node current = map.get(key);
		remove(current);
		current.value = value;
		addNodeFirst(current);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			remove(lru);
			map.remove(lru.key);
			// remove lru
		}
		Node newNode = new Node(key, value);
		addNodeFirst(newNode);
		map.put(key, newNode);
	}
}


/*  ----
  h-1-t
     ---
*/
private void remove(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}


/*
    -2-
   h   1-t
*/
private void addNodeFirst(Node node) {
	Node next = head.next;	

	node.prev = head;
	node.next = next;

	next.prev = node;
	head.next = node;	
}


private class Node {
	int key = 0;
	int value = 0;
	Node prev;
	Node next;

	Node() {
	}
	Node(int key, int value) {
		this.key = key;
		this.value = value;
	}
}	

}
