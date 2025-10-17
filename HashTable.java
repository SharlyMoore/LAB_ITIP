import java.util.LinkedList;

public class HashTable<K, V> {
    private LinkedList<Entry>[] table;
    private int size;
    
    public HashTable() {
        table = new LinkedList[16];
        size = 0;
    }
    
    private class Entry {
        K key;
        V value;
        
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private int hash(K key) {
        return Math.abs(key.hashCode()) % table.length;
    }
    
    public void put(K key, V value) {
        int index = hash(key);
        
        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }
        
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        
        table[index].add(new Entry(key, value));
        size++;
    }
    
    public V get(K key) {
        int index = hash(key);
        
        if (table[index] == null) {
            return null;
        }
        
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        
        return null;
    }
    
    public V remove(K key) {
        int index = hash(key);
        
        if (table[index] == null) {
            return null;
        }
        
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                V value = entry.value;
                table[index].remove(entry);
                size--;
                return value;
            }
        }
        return null;
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }

    public static void main(String[] args) {
        HashTable<String, Integer> hashTable = new HashTable<>();
        
        hashTable.put("apple", 10);
        hashTable.put("banana", 20);
        hashTable.put("orange", 30);
        
        System.out.println("Размер: " + hashTable.size());
        System.out.println("Пустая? " + hashTable.isEmpty());
        
        System.out.println("apple: " + hashTable.get("apple"));
        System.out.println("banana: " + hashTable.get("banana"));
        
        hashTable.put("apple", 15);
        System.out.println("apple после обновления: " + hashTable.get("apple"));
        
        Integer removed = hashTable.remove("banana");
        System.out.println("Удалено: " + removed);
        System.out.println("Размер после удаления: " + hashTable.size());
    }

}