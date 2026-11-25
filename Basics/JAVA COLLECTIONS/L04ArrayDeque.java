//TODO: Demonstrate ArrayDeque as a double-ended queue (add/remove at both ends)
// Time: O(1) per end operation
// Space: O(n) - backing array

/*
! Reference demo of ArrayDeque — the resizable double-ended queue that works as stack AND queue: offer/peek/poll at BOTH ends, push/pop for LIFO usage, plus getFirst/getLast, descendingIterator, toArray.
*/

/*
! Run the file as its own main; every operation prints state, and the TEST line captures the expected stdout for replay.
*/

//! All end operations are O(1) amortized on a circular backing array; nulls aren't allowed and it's not thread-safe.
//! One object, three personalities: push/pop (head) = stack, offer/poll (tail/head) = queue, offerFirst/pollLast = full deque.
//! The file's closing note: prefer ArrayDeque over LinkedList and the legacy Stack class for both stack and queue work.

import java.util.ArrayDeque;
import java.util.Iterator;

// ArrayDeque: Resizable array-based double-ended queue
// Features: Both ends access, no nulls, not thread-safe, faster than LinkedList
public class L04ArrayDeque{
    public static void main(String[] args){
        ArrayDeque<Integer> adq = new ArrayDeque<>();
        
        // Adding elements
        adq.offer(90);       // Add to tail
        adq.offer(20);
        adq.offer(30);
        adq.offer(40);
        adq.offerFirst(50);  // Add to head
        adq.offerLast(60);   // Add to tail
        
        System.out.println("ArrayDeque: " + adq);
        
        // Peeking (no removal)
        System.out.println("peek(): " + adq.peek());         // Head element
        System.out.println("peekFirst(): " + adq.peekFirst()); // Head element
        System.out.println("peekLast(): " + adq.peekLast());   // Tail element
        
        // Removing elements
        System.out.println("poll(): " + adq.poll());         // Remove from head
        System.out.println("After poll: " + adq);
        System.out.println("pollFirst(): " + adq.pollFirst()); // Remove from head
        System.out.println("After pollFirst: " + adq);
        System.out.println("pollLast(): " + adq.pollLast());   // Remove from tail
        System.out.println("After pollLast: " + adq);
        
        // Clear
        adq.clear();
        System.out.println("After clear: " + adq);
        
        // Stack operations (LIFO)
        adq.push(100);    // Add to head
        adq.push(200);
        System.out.println("After push: " + adq);
        System.out.println("pop(): " + adq.pop());  // Remove from head
        
        // Queue operations (FIFO)
        adq.add(300);     // Add to tail
        System.out.println("After add: " + adq);
        System.out.println("remove(): " + adq.remove()); // Remove from head
        
        // Direct access
        System.out.println("element(): " + adq.element()); // Head (throws if empty)
        System.out.println("getFirst(): " + adq.getFirst()); // Head
        System.out.println("getLast(): " + adq.getLast());   // Tail
        
        // Utility methods
        System.out.println("size(): " + adq.size());
        System.out.println("isEmpty(): " + adq.isEmpty());
        System.out.println("contains(30): " + adq.contains(30));
        
        // Iteration
        System.out.print("Forward: ");
        for(Integer num : adq) System.out.print(num + " ");
        System.out.println();
        
        System.out.print("Reverse: ");
        Iterator<Integer> iter = adq.descendingIterator();
        while(iter.hasNext()) System.out.print(iter.next() + " ");
        System.out.println();
        
        // Array conversion and clear
        System.out.println("toArray(): " + java.util.Arrays.toString(adq.toArray()));
        adq.clear();
        System.out.println("After clear isEmpty(): " + adq.isEmpty());
        
        // Use cases: Stack (push/pop), Queue (offer/poll), Deque (both ends)
        // Preferred over LinkedList and legacy Stack class
    }
}

// TEST:  -> ArrayDeque: [50, 90, 20, 30, 40, 60]\npeek(): 50\npeekFirst(): 50\npeekLast(): 60\npoll(): 50\nAfter poll: [90, 20, 30, 40, 60]\npollFirst(): 90\nAfter pollFirst: [20, 30, 40, 60]\npollLast(): 60\nAfter pollLast: [20, 30, 40]\nAfter clear: []\nAfter push: [200, 100]\npop(): 200\nAfter add: [100, 300]\nremove(): 100\nelement(): 300\ngetFirst(): 300\ngetLast(): 300\nsize(): 1\nisEmpty(): false\ncontains(30): false\nForward: 300 \nReverse: 300 \ntoArray(): [300]\nAfter clear isEmpty(): true
