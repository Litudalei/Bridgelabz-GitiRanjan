import java.util.LinkedList;

class MyHashTable2<K, V> {

    private final int SIZE = 20;
    LinkedList<MyMapNode<K, V>>[] buckets;

    public MyHashTable2() {
        buckets = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getBucketIndex(K key) {
        int hash = Math.abs(key.hashCode());
        return hash % SIZE;
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) {
                node.value = value;  // Update value
                return;
            }
        }

        bucketList.add(new MyMapNode<>(key, value));
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) return node.value;
        }
        return null;
    }

    // ---------- REMOVE KEY FROM HASH TABLE ----------
    public void remove(K key) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        MyMapNode<K, V> toRemove = null;

        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) {
                toRemove = node;
                break;
            }
        }

        if (toRemove != null) {
            bucketList.remove(toRemove);
            System.out.println("Removed word: " + key);
        } else {
            System.out.println("Word not found: " + key);
        }
    }

    public void display() {
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Bucket " + i + " → ");
            for (MyMapNode<K, V> node : buckets[i]) {
                System.out.print("[" + node.key + " : " + node.value + "] ");
            }
            System.out.println();
        }
    }
}
