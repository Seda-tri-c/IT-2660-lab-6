import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static int DEFAULT_INITIAL_CAPACITY = 4;
    private static float DEFAULT_MAX_LOAD_FACTOR = 0.75f;

    private LinkedList<Entry<K, V>>[] table;
    private int capacity;
    private float loadFactorThreshold;
    private int size = 0;

    public MyHashMap() {
        this(DEFAULT_INITIAL_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
    }

    public MyHashMap(int initialCapacity, float loadFactorThreshold) {
        this.capacity = initialCapacity;
        this.loadFactorThreshold = loadFactorThreshold;
        table = new LinkedList[capacity];
    }

    private int hash(int hashCode) {
        return Math.abs(hashCode) % capacity;
    }

    @Override
    public void clear() {
        size = 0;
        table = new LinkedList[capacity];
    }

    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @Override
    public boolean containsValue(V value) {
        for (LinkedList<Entry<K, V>> bucket : table) {
            if (bucket != null) {
                for (Entry<K, V> entry : bucket) {
                    if (entry.value.equals(value))
                        return true;
                }
            }
        }
        return false;
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        Set<Entry<K, V>> set = new HashSet<>();
        for (LinkedList<Entry<K, V>> bucket : table) {
            if (bucket != null)
                set.addAll(bucket);
        }
        return set;
    }

    @Override
    public V get(K key) {
        int index = hash(key.hashCode());
        LinkedList<Entry<K, V>> bucket = table[index];

        if (bucket != null) {
            for (Entry<K, V> entry : bucket) {
                if (entry.key.equals(key))
                    return entry.value;
            }
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Set<K> keySet() {
        Set<K> set = new HashSet<>();
        for (Entry<K, V> entry : entrySet())
            set.add(entry.key);
        return set;
    }

    @Override
    public V put(K key, V value) {
        int index = hash(key.hashCode());

        if (table[index] == null)
            table[index] = new LinkedList<>();

        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                V oldValue = entry.value;
                entry.value = value; // update
                return oldValue;
            }
        }

        table[index].add(new Entry<>(key, value));
        size++;

        if (size > capacity * loadFactorThreshold)
            resize();

        return value;
    }

    private void resize() {
        Set<Entry<K, V>> entries = entrySet();

        capacity *= 2;
        table = new LinkedList[capacity];
        size = 0;

        for (Entry<K, V> entry : entries)
            put(entry.key, entry.value);
    }

    @Override
    public void remove(K key) {
        int index = hash(key.hashCode());

        LinkedList<Entry<K, V>> bucket = table[index];
        if (bucket != null) {
            Iterator<Entry<K, V>> iterator = bucket.iterator();
            while (iterator.hasNext()) {
                Entry<K, V> entry = iterator.next();
                if (entry.key.equals(key)) {
                    iterator.remove();
                    size--;
                    return;
                }
            }
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Set<V> values() {
        Set<V> set = new HashSet<>();
        for (Entry<K, V> entry : entrySet())
            set.add(entry.value);
        return set;
    }
}
