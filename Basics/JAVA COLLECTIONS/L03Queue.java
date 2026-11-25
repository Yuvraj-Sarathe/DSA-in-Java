//TODO: Demonstrate Queue via LinkedList and PriorityQueue (FIFO / heap ordering)
// Time: O(1) enqueue/dequeue on LinkedList, O(log n) on PriorityQueue
// Space: O(n) - queue contents

/*
! Reference demo of Queue semantics: a LinkedList-backed FIFO queue (offer/poll/peek) side by side with PriorityQueue, where poll() takes the SMALLEST element — heap order, not arrival order.
*/

/*
! Covers the exception-throwing twins (add/remove/element), toArray, addAll/removeAll/retainAll, then builds an Integer and a String PriorityQueue and shows poll() ordering (alphabetical for strings — note the uppercase-vs-lowercase ordering in the output). Run as its own main.
*/

import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;

// A Queue is a FIFO (First-In, First-Out) data structure.
// Add from rear, delete from front

public class L03Queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(12);
        queue.offer(39);
        queue.offer(52);
        queue.offer(67);

        System.out.println("Queue: " + queue);

        System.out.println("Poll: " + queue.poll()); // poll removes the first element in the queue
        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek()); // peek returns the first element in the queue without removing it
        System.out.println("Size: " + queue.size());
        System.out.println("IsEmpty: " + queue.isEmpty());

        System.out.println("Contains 39: " + queue.contains(39));

        // add() - Similar to offer() but throws exception if capacity restricted
        queue.add(88);
        System.out.println("After add(88): " + queue);

        // remove() - Similar to poll() but throws exception if queue is empty
        System.out.println("Remove: " + queue.remove());
        System.out.println("After remove(): " + queue);

        // element() - Similar to peek() but throws exception if queue is empty
        System.out.println("Element: " + queue.element());

        // toArray() - Convert queue to array for iteration or processing
        Object[] arr = queue.toArray();
        System.out.println("ToArray length: " + arr.length);

        // addAll() - Add all elements from another collection
        Queue<Integer> queue2 = new LinkedList<>();
        queue2.offer(100);
        queue2.offer(200);
        queue.addAll(queue2);
        System.out.println("After addAll: " + queue);

        // removeAll() - Remove all elements that exist in another collection
        queue.removeAll(queue2);
        System.out.println("After removeAll: " + queue);

        // retainAll() - Keep only elements that exist in another collection
        Queue<Integer> keepThese = new LinkedList<>();
        keepThese.offer(52);
        queue.retainAll(keepThese);
        System.out.println("After retainAll: " + queue);

        queue.clear();
        System.out.println("Clear Queue: " + queue);
        System.out.println("IsEmpty after clear: " + queue.isEmpty());
    
        //! Priority Queue
        Queue<Integer> pq = new PriorityQueue<>(/* Comparator.reverseOrder() makes priority reversed*/);
        pq.offer(99);
        pq.offer(39);
        pq.offer(52);
        pq.offer(67);
        System.out.println("Priority Queue: " + pq);
        pq.poll(); //removes the first element in the queue(lowest priority)(smallest number)
        System.out.println("Priority Queue after Poll: " + pq);
        
        Queue<String> spq = new PriorityQueue<>();
        spq.offer("Yuvraj");
        spq.offer("Prince");
        spq.offer("Hina");//unsafe
        spq.offer("hina");//safe
        spq.offer("Mikky");
        System.out.println("String Priority Queue: " + spq);
        spq.poll();//del Hina due to alphabetical order
        System.out.println("String Priority Queue: " + spq);

    }
}

// TEST:  -> Queue: [12, 39, 52, 67]\nPoll: 12\nQueue: [39, 52, 67]\nPeek: 39\nSize: 3\nIsEmpty: false\nContains 39: true\nAfter add(88): [39, 52, 67, 88]\nRemove: 39\nAfter remove(): [52, 67, 88]\nElement: 52\nToArray length: 3\nAfter addAll: [52, 67, 88, 100, 200]\nAfter removeAll: [52, 67, 88]\nAfter retainAll: [52]\nClear Queue: []\nIsEmpty after clear: true\nPriority Queue: [39, 67, 52, 99]\nPriority Queue after Poll: [52, 67, 99]\nString Priority Queue: [Hina, Mikky, Prince, hina, Yuvraj]\nString Priority Queue: [Mikky, Yuvraj, Prince, hina]
