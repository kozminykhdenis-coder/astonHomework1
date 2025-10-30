package MyHashMap;

public class MySimpleHashMap<K, V> {

    static class Node<K,V> {
        final K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    private Node<K, V>[] table;
    private int size;
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    public MySimpleHashMap() {
        table = new Node[INITIAL_CAPACITY];
        size = 0;
    }
    public V put(K key, V value) {
        if(size >= table.length * LOAD_FACTOR) {
            resize();
        }
        int hash = hash(key);
        int index = getIndex(hash,table.length);

        Node<K, V> current = table[index];
        while(current!=null){
            if(isKeysEquals(current.key,key)){
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }
        Node<K, V> newNode = new Node<>(key,value,table[index]);
        table[index] = newNode;
        size++;
        return null;
    }
    public V get(K key) {
        int hash = hash(key);
        int index = getIndex(hash, table.length);

        Node<K,V> current = table[index];
        while(current != null){
            if(isKeysEquals(current.key, key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
    public V remove(K key) {
        int hash = hash(key);
        int index = getIndex(hash, table.length);

        Node<K,V> current = table[index];
        Node<K,V> prev = null;

        while(current != null) {
            if(isKeysEquals(current.key, key)){
                if(prev == null) {
                    table[index] = current.next;
                }
                else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    private int hash(K key) {
        if(key == null) {
            return 0;
        }
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }
    private int getIndex(int hash, int tableLength) {
        return hash & (tableLength - 1);
    }
    private boolean isKeysEquals(K key1, K key2) {
        if(key1 == key2) {
            return true;
        } else if (key1 == null || key2 == null) {
            return false;
        }
        return key1.equals(key2);
    }
    private void resize() {
        Node<K, V>[] oldTable = table;
        int newCapacity = oldTable.length * 2;
        table = new Node[newCapacity];
        for(Node<K, V> node : oldTable) {
            while(node != null){
                Node<K, V> next = node.next;
                int newIndex = getIndex(hash(node.key), newCapacity);
                node.next = table[newIndex];
                table[newIndex] = node;

                node = next;
            }
        }
    }
}