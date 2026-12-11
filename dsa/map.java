package dsa;

import java.util.HashMap;

public class map {
    public static void main(String[] args) {
        // Map<Integer,Integer> mp = new HashMap<>();
        HashMap<Integer, Integer> mp = new HashMap<>();

        mp.put(1, 1); // inserting the values
        mp.put(2, 13);
        mp.put(3, 18);
        mp.put(4, 89);   
        
        for (int i = 1; i <= mp.size(); i++) { // size() - to find the size of the map
            System.out.println(mp.get(i)); // get() - to print the map value
        }

        mp.remove(3); // Remove the value

        System.out.print(mp); // print the entire map

        System.out.print(mp.containsKey(4)); // check wheather the element is present in the map or not

        // To print all the Keys using loop

        for (int key : mp.keySet()) {
            System.out.println(key);
        }

        // To print all the Values using loop
        for (int value : mp.values()) {
            System.out.println(value);
        }
    }
}

// Hashmap - It stores the data in key value pair

// HashMap<String, Integer> map = new HashMap<>();

// The Key should be unique and values can be duplicate


// Types

// HashMap - use for normal map
// HashMap<Integer, Integer> mp = new HashMap<>();
// LinkedHashMap - it will maintain the insertion order
// LinkedHashMap<Integer, Integer> mp = new LinkedHashMap<>();
// TreeMap    - It will sort the map in ascending order
// TreeMap<Integer, Integer> mp = new TreeMap<>();



// put(key, value)              - Add a key-value pair / update value

// get(key)                     - Get the value of a key

// getOrDefault(key, default)   - Get value if key exists, otherwise return default value 
// mp(num , mp.getOrDefault(mp.num , 0) + 1)

// remove(key)                  - Remove a key-value pair

// containsKey(key)             - Check whether a key exists

// containsValue(value)         - Check whether a value exists

// size()                       - Get the number of key-value pairs

// isEmpty()                    - Check whether the map is empty

// clear()                      - Remove all key-value pairs

// keySet()                     - Get all keys

// values()                     - Get all values

// entrySet()                   - Get all key-value pairs