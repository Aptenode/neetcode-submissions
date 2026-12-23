class LRUCache {


/*

get time: O(1)
get space: O(1)

put time: O(1)
put space: O(1)
*/



Node head = new Node(0,0);
Node tail = new Node(0,0);
int capacity = 0;
Map<Integer, Node> map = new HashMap<>();


public LRUCache(int capacity) {
	this.capacity = capacity;
	head.next = tail;
	tail.prev = head;
}

/*
h <-> 4 <-> 3 <-> 2 <-> t
capa=3
map=[(2)(3)(4)]
*/

public int get(int key) {
	if(!map.containsKey(key)) {
		return -1;
	}

	Node node = map.get(key);
	this.delete(node);
	this.addNodeFirst(node);
	
    return node.value;
}


/*
    
h <-> 4 <-> 1 <-> 2 <-> t
capa=3
map=[(1)(2)(4)]
*/

public void put(int key, int value) {
	if(map.containsKey(key)) {
		Node node = map.get(key);
		node.value = value;
        this.delete(node);
		this.addNodeFirst(node);
	} else {
		if(map.size() == capacity) {
			Node lru = tail.prev;
			map.remove(lru.key);
			this.delete(lru);
		}
		Node node = new Node(key, value);
		this.addNodeFirst(node);
		map.put(key, node);
	}
}

/*
h <-> 1 <-> t

*/
private void delete(Node node) {
	node.next.prev = node.prev;
	node.prev.next = node.next;
}
/*
   3
h <-> 2 <-> 1 <-> t

*/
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
	public Node(int key, int value) {
		this.key = key;
		this.value = value;
	}
}

}
