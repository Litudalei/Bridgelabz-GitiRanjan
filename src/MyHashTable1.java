import java.util.LinkedList;

class MyHashTable1<K, V> {

    private final int SIZE = 20;   // More buckets for large paragraph
    LinkedList<MyMapNode<K, V>>[] buckets;

    public MyHashTable1() {
        buckets = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getBucketIndex(K key) {
        int hash = Math.abs(key.hashCode());
        return hash % SIZE;      // index based on hashcode
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        // Check if word already exists → update frequency
        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) {
                node.value = value;
                return;
            }
        }

        // If not present → insert new node
        bucketList.add(new MyMapNode<>(key, value));
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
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
