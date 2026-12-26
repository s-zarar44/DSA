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
class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode oddHead = head;
        ListNode evenHead = head.next;

        ListNode tempOdd = oddHead;
        ListNode tempEven = evenHead;

        while (tempOdd.next != null || tempEven.next != null) {
            if (tempOdd.next != null) {
                tempOdd.next = tempOdd.next.next;
                tempOdd = tempOdd.next == null ? tempOdd : tempOdd.next;
            }  

            if (tempEven.next != null) {
                tempEven.next = tempEven.next.next;
                tempEven = tempEven.next == null ? tempEven : tempEven.next;
            }
        }

        tempOdd.next = evenHead;

        return oddHead;
    }
}