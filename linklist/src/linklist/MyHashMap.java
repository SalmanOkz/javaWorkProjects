package linklist;


public class MyHashMap {

    private final static int TABLE_SIZE = 128;

    private HashEntry[] table;



    public MyHashMap() {

        table = new HashEntry[TABLE_SIZE];

        for (int i = 0; i < TABLE_SIZE; i++)

            table[i] = null;

    }



    public int get(int key) {

        int hash = (key % TABLE_SIZE);

        while (table[hash] != null && table[hash].getKey() != key)

            hash = (hash + 1) % TABLE_SIZE;

        if (table[hash] == null)

            return -1;

        else

            return table[hash].getValue();

    }



    public void put(int key, int value) {

        int hash = (key % TABLE_SIZE);

        while (table[hash] != null && table[hash].getKey() != key)

            hash = (hash + 1) % TABLE_SIZE;

        table[hash] = new HashEntry(key, value);

    }



    private static class HashEntry {

        private int key;

        private int value;



        public HashEntry(int key, int value) {

            this.key = key;

            this.value = value;

        }



        public int getKey() {

            return key;

        }



        public int getValue() {

            return value;

        }

    }



public static void main(String[] args) {

    // Create an instance of MyHashMap

    MyHashMap myHashMap = new MyHashMap();



    // Demonstrate adding and retrieving values

    myHashMap.put(1, 100);

    myHashMap.put(2, 200);

    System.out.println("Value for key 1: " + myHashMap.get(1));

    System.out.println("Value for key 2: " + myHashMap.get(2));



    // Demonstrate removing a key-value pair

   // myHashMap.remove(1);

    //System.out.println("Value for key 1 after removal: " + myHashMap.get(1));

}

}