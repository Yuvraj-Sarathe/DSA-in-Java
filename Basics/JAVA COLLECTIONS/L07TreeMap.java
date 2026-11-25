//TODO: Demonstrate TreeMap (Red-Black tree) sorted-key operations
// Time: O(log n) per put/get
// Space: O(n) - map entries

/*
! Reference demo of TreeMap — the Red-Black tree Map that keeps keys SORTED: put/get at O(log n), always-sorted iteration, and the NavigableMap extras: firstEntry/lastEntry, ceilingEntry/floorEntry (>= / <= a key), higherEntry/lowerEntry (strictly > / <), subMap range views, pollFirstEntry/pollLastEntry, and descendingMap.
*/

/*
! Run as its own main; no null keys allowed, null values fine.
*/

import java.util.Map;
import java.util.TreeMap;

public class L07TreeMap {

    public static void main(String[] args) {
        //! TreeMap: Red-Black tree based Map implementation
        // Features: Sorted by keys (natural order or custom comparator), O(log n) operations
        // No null keys, allows null values
        
        Map<String, Integer> treeMap = new TreeMap<>();
        
        // Adding elements
        treeMap.put("Banana", 2);
        treeMap.put("Apple", 1);
        treeMap.put("Cherry", 3);
        treeMap.put("Date", 4);
        
        System.out.println("TreeMap (sorted by keys): " + treeMap); // Keys are sorted alphabetically
        
        // Accessing elements
        System.out.println("Value for Apple: " + treeMap.get("Apple"));
        System.out.println("Contains key 'Cherry': " + treeMap.containsKey("Cherry"));
        System.out.println("Contains value 4: " + treeMap.containsValue(4));
        
        // Removing elements
        treeMap.remove("Banana");
        System.out.println("After removing Banana: " + treeMap);
        
        // Iterating through TreeMap (keys are always sorted)
        System.out.println("Iterating through entries:");
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
        
        System.out.println("Keys: " + treeMap.keySet());
        System.out.println("Values: " + treeMap.values());
        
        // NavigableMap methods (specific to TreeMap)
        System.out.println("First entry: " + ((TreeMap<String, Integer>) treeMap).firstEntry());
        System.out.println("Last entry: " + ((TreeMap<String, Integer>) treeMap).lastEntry());
        System.out.println("Ceiling entry for 'C': " + ((TreeMap<String, Integer>) treeMap).ceilingEntry("C")); // >= C (smallest key >= given key)
        System.out.println("Floor entry for 'C': " + ((TreeMap<String, Integer>) treeMap).floorEntry("C")); // <= C (largest key <= given key)
        System.out.println("Higher entry for 'Cherry': " + ((TreeMap<String, Integer>) treeMap).higherEntry("Cherry")); // > Cherry
        System.out.println("Lower entry for 'Cherry': " + ((TreeMap<String, Integer>) treeMap).lowerEntry("Cherry"));   // < Cherry

        // Submaps
        System.out.println("\nSubMap from Apple (inclusive) to Date (exclusive): " + ((TreeMap<String, Integer>) treeMap).subMap("Apple", "Date"));

        // Polling (removing) first and last entries
        System.out.println("\nPolling first entry: " + ((TreeMap<String, Integer>) treeMap).pollFirstEntry());
        System.out.println("Map after polling first: " + treeMap);

        System.out.println("Polling last entry: " + ((TreeMap<String, Integer>) treeMap).pollLastEntry());
        System.out.println("Map after polling last: " + treeMap);

        // Descending order view: returns reverse-ordered view of the map
        treeMap.put("Fig", 5);
        treeMap.put("Grape", 6);
        System.out.println("\nOriginal map: " + treeMap);
        System.out.println("Descending map view: " + ((TreeMap<String, Integer>) treeMap).descendingMap());
    }
}


// TEST:  -> TreeMap (sorted by keys): {Apple=1, Banana=2, Cherry=3, Date=4}\nValue for Apple: 1\nContains key 'Cherry': true\nContains value 4: true\nAfter removing Banana: {Apple=1, Cherry=3, Date=4}\nIterating through entries:\nApple => 1\nCherry => 3\nDate => 4\nKeys: [Apple, Cherry, Date]\nValues: [1, 3, 4]\nFirst entry: Apple=1\nLast entry: Date=4\nCeiling entry for 'C': Cherry=3\nFloor entry for 'C': Apple=1\nHigher entry for 'Cherry': Date=4\nLower entry for 'Cherry': Apple=1\n\nSubMap from Apple (inclusive) to Date (exclusive): {Apple=1, Cherry=3}\n\nPolling first entry: Apple=1\nMap after polling first: {Cherry=3, Date=4}\nPolling last entry: Date=4\nMap after polling last: {Cherry=3}\n\nOriginal map: {Cherry=3, Fig=5, Grape=6}\nDescending map view: {Grape=6, Fig=5, Cherry=3}
