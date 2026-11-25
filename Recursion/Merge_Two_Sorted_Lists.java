//TODO: Merge two sorted linked lists into one sorted list using recursion - LeetCode 21
// Time: O(n + m) - one node merged per call
// Space: O(n + m) - recursion stack
// SOLVE: ListNode mergeTwoLists(ListNode list1, ListNode list2)

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/*
! You are given the heads of two sorted linked lists list1 and list2. Merge the two lists into one sorted list by splicing together the nodes of the first two lists — reuse the existing nodes, don't create new ones.
*/

/*
! Return the head of the merged linked list.
*/

/*
! Examples: [1,2,4] + [1,3,4] → [1,1,2,3,4,4]; two empty lists → []; [] + [0] → [0].
*/

//! Recursive merge: the smaller head is the answer's head, and its next pointer is the merge of the rest.
//! Base cases: if either list is null, the other list IS the merged result — nothing left to compare.
//! Each call attaches exactly one node, so O(n + m) time; the recursion stack is O(n + m) deep in the worst case.

class Merge_Two_Sorted_Lists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        if (list1.val < list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        }
        else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }
}

// TEST: list1=[1,2,4], list2=[1,3,4] -> [1,1,2,3,4,4]
// TEST: list1=[], list2=[] -> []
// TEST: list1=[], list2=[0] -> [0]
