import java.util.LinkedList;

class MyHashTable<K, V> {

    private final int SIZE = 10;
    LinkedList<MyMapNode<K, V>>[] buckets;

    public MyHashTable() {
        buckets = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getBucketIndex(K key) {
        int hashCode = Math.abs(key.hashCode());
        return hashCode % SIZE;
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        LinkedList<MyMapNode<K, V>> bucketList = buckets[index];

        for (MyMapNode<K, V> node : bucketList) {
            if (node.key.equals(key)) {
                node.value = value; // update count
                return;
            }
        }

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
}
