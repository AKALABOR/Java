package storage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Repository<K, V> implements Iterable<V> {
    private final Map<K, V> storage = new LinkedHashMap<>();

    public boolean add(K key, V value) {
        if (key == null || value == null) {
            return false;
        }
        return storage.putIfAbsent(key, value) == null;
    }

    public V findByKey(K key) {
        return storage.get(key);
    }

    public int size() {
        return storage.size();
    }

    public List<V> getSorted(Comparator<V> comparator) {
        List<V> result = new ArrayList<>(storage.values());
        Collections.sort(result, comparator);
        return Collections.unmodifiableList(result);
    }

    @Override
    public Iterator<V> iterator() {
        return Collections.unmodifiableCollection(storage.values()).iterator();
    }
}
