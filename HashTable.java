import java.util.LinkedList;

// Node to store key-value pair inside each bucket
class Entry {
    String key;
    int value;

    Entry(String key, int value) {
        this.key = key;
        this.value = value;
    }
}

// Hash Table using Separate Chaining for collision handling
class HashTable {
    private LinkedList<Entry>[] buckets;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // Hash function to map key to a bucket index
    private int hash(String key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode) % capacity;
    }

    // Insert or update a key-value pair
    public void put(String key, int value) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value; // update existing key
                return;
            }
        }

        bucket.add(new Entry(key, value)); // collision handled by chaining
        size++;
    }

    // Retrieve value for a given key
    public Integer get(String key) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null; // key not found
    }

    // Remove a key-value pair
    public boolean remove(String key) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                bucket.remove(entry);
                size--;
                return true;
            }
        }
        return false; // key not found
    }

    // Check if key exists
    public boolean containsKey(String key) {
        return get(key) != null;
    }

    // Display all buckets and their chained entries
    public void display() {
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Entry entry : buckets[i]) {
                System.out.print("[" + entry.key + " -> " + entry.value + "] ");
            }
            System.out.println();
        }
    }

    public int getSize() {
        return size;
    }
}

// Menu-driven test class
public class Main {
    public static void main(String[] args) {
        HashTable table = new HashTable(7);

        table.put("apple", 10);
        table.put("banana", 20);
        table.put("grape", 30);
        table.put("mango", 40);   // may collide with an existing key's bucket
        table.put("melon", 50);   // demonstrates chaining on collision

        System.out.println("----- Hash Table State -----");
        table.display();

        System.out.println("\nGet 'banana': " + table.get("banana"));
        System.out.println("Contains 'grape': " + table.containsKey("grape"));

        table.remove("apple");
        System.out.println("\nAfter removing 'apple':");
        table.display();

        System.out.println("\nTotal entries: " + table.getSize());
    }
}
