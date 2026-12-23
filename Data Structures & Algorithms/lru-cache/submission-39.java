class LRUCache {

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
     
    
    h <-> (1) <-> t

m=[{1,(1)}]

   
    time: O(1)
    space: O(1)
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

/*     
    time: O(1)
    space: O(1)

	 (3)
    (h) <-> (3-1) <-> (t)

[{3,(3)}]

*/
public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node current = map.get(key);
		current.value = value;
		this.remove(current);
		this.addNodeFirst(current);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			this.remove(lru);
			map.remove(lru.key);
		}
		Node newNode = new Node(key, value);
		this.addNodeFirst(newNode);
		map.put(key, newNode);
	}
}


/* 
         (3)
    (h) <-> (1) <-> (t)
*/

private void remove(Node node) {
	node.prev.next = node.next;
	node.next.prev = node.prev;
}

/* 
       <- (3) ->
    (h) <-> (1) <-> (t)
*/

private void addNodeFirst(Node node) {
	node.next = head.next;
	node.prev = head;
	head.next.prev = node;
	head.next = node;
}


private final class Node {
	int key = -1;
	int value = -1;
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
