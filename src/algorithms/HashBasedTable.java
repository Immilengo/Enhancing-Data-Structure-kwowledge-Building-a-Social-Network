package src.algorithms;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

public class HashBasedTable<R, C, V> {
    private Map<R, Map<C,V>> table;

    public HashBasedTable(){
        this.table = new Hashtable<>();
    }

    public void put(R rowKey, C columnKey, V value){
        table.computeIfAbsent(rowKey, n -> new HashMap<>()).put(columnKey, value);
    }

    public V get(R rowKey, C columnKey){
        Map<C, V> row = table.get(rowKey);
        return row != null ? row.get(columnKey) : null;
    }

    public boolean contains(R rowKey, C columnKey){
        Map<C, V> row = table.get(rowKey);
        return row != null && row.containsKey(columnKey);
    }

    public Set<R> rowKeySet(R rowKey){
        return table.keySet();
    }

    public Map<C, V> row(R rowKey){
        return table.getOrDefault(rowKey, new HashMap<>());
    }
}
