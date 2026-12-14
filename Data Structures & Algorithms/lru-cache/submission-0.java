class LRUCache {
    class Node {
        int key, val;
        Node prev, next;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    Map<Integer,Node> map ;
    Node head, tail;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        
        head = new Node(0,0);
        tail = new Node(0,0);

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return - 1;
        }

        Node node = map.get(key);
        //mark as recently used
        remove(node);
        addToFront(node);

        return node.val;
    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev ;
    }
    
    private void addToFront(Node node){
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.val  = value;

            remove(node);
            addToFront(node);
        }else{
            Node node = new Node(key,value);

            map.put(key,node);
            addToFront(node);

            if(map.size() > capacity){
                Node lru = tail.prev;

                remove(lru);
                //remove lru nodes entry from hashmap
                map.remove(lru.key);
            }
        }
    }
}
