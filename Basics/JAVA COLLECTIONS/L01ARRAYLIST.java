//TODO: Demonstrate ArrayList operations: add, get, set, remove, iterate
// Time: O(1) get/set, O(n) remove-by-value, amortized O(1) add
// Space: O(n) - backing array of the list

/*
! Reference demo of ArrayList — the dynamic resizable array — walking the full API: add (end + at index), addAll, contains, get, remove (by index AND by value), set, size, clear, isEmpty, containsAll, indexOf/lastIndexOf, subList, toArray, clone, ensureCapacity/trimToSize, plus three iteration styles.
*/

/*
! Run the file as its own main; every operation prints its effect, and the TEST line captures the complete expected stdout for replay.
*/

//! Cost model is the real lesson: add amortized O(1), get/set O(1), remove-by-value O(n) — know which operations are cheap.
//! Gotcha shown live: `marks.remove(Integer.valueOf(100))` — remove(Object) vs remove(int index); boxing decides which overload fires.
//! Iteration three ways: indexed for, enhanced for, Iterator with hasNext/next.

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class L01ARRAYLIST {
    public static void main(String[] args) {
        // Create ArrayList - dynamic resizable array
        ArrayList<String> studentsName = new ArrayList<>();
        studentsName.add("Yuvraj"); // Add element

        List<Integer> marks = new ArrayList<>();
        marks.add(90); // Add elements
        marks.add(80);

        System.out.println(studentsName);
        System.out.println(marks);
        marks.add(100); // Add to end
        System.out.println(marks);

        marks.add(1, 99); // Insert at index 1
        System.out.println(marks);

        List<String> newList = new ArrayList<>();
        newList.add("Mikky");
        newList.add("Prince");
        
        System.out.println(studentsName);
        System.out.println(newList);
        studentsName.addAll(newList); // Add all elements from another list
        System.out.println(studentsName);

        System.out.println(studentsName.contains("Yuvraj")); // Check if exists
        System.out.println(studentsName.contains("Mikky"));

        System.out.println(marks.get(2)); // Get element at index
        marks.remove(2); // Remove by index
        System.out.println(marks.get(2));
        System.out.println(marks);
        marks.remove(Integer.valueOf(100)); // Remove by value
        System.out.println(marks);
        System.out.println("Size:" + marks.size()); // Get size

        studentsName.clear(); // Remove all elements
        System.out.println(studentsName);

        System.out.println(studentsName.isEmpty()); // Check if empty
        System.out.println(marks.isEmpty());

        System.out.println(marks.containsAll(studentsName)); // Check if contains all
        System.out.println(studentsName.containsAll(marks));

        System.out.println(marks);
        marks.set(0, 400); // Update element at index
        marks.set(1, 500);
        System.out.println(marks);

        // Iteration methods
        for(int i=0; i<marks.size(); i++){ // Traditional for loop
            System.out.println("The element is " + marks.get(i));
        }

        for(Integer element: marks){ // Enhanced for loop
            System.out.println("Foreach element is " + element);
        }

        Iterator<Integer> it = marks.iterator(); // Iterator

        while(it.hasNext()){ // hasNext will run until there is no more element to run
            System.out.println("Iterator element is " + it.next());
        }

        // Additional ArrayList operations
        marks.add(400); // Add duplicate for testing
        System.out.println(marks.indexOf(400)); // Find first occurrence index
        System.out.println(marks.lastIndexOf(400)); // Find last occurrence index
        
        List<Integer> subMarks = marks.subList(0, 2); // Get sublist (from index 0 to 1)
        System.out.println("Sublist: " + subMarks);
        
        Object[] array = marks.toArray(); // Convert to array
        System.out.println("Array length: " + array.length);
        
        ArrayList<Integer> clonedMarks = (ArrayList<Integer>) ((ArrayList<Integer>) marks).clone(); // Clone ArrayList
        System.out.println("Cloned: " + clonedMarks);
        
        ((ArrayList<Integer>) marks).ensureCapacity(20); // Ensure minimum capacity
        ((ArrayList<Integer>) marks).trimToSize(); // Trim capacity to current size
        
        System.out.println("Final marks: " + marks);

    }
}

// TEST:  -> [Yuvraj]\n[90, 80]\n[90, 80, 100]\n[90, 99, 80, 100]\n[Yuvraj]\n[Mikky, Prince]\n[Yuvraj, Mikky, Prince]\ntrue\ntrue\n80\n100\n[90, 99, 100]\n[90, 99]\nSize:2\n[]\ntrue\nfalse\ntrue\nfalse\n[90, 99]\n[400, 500]\nThe element is 400\nThe element is 500\nForeach element is 400\nForeach element is 500\nIterator element is 400\nIterator element is 500\n0\n2\nSublist: [400, 500]\nArray length: 3\nCloned: [400, 500, 400]\nFinal marks: [400, 500, 400]
