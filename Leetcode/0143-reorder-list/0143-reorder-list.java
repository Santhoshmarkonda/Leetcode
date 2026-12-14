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
    public void reorderList(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = slow.next;
        slow.next = null;
        
        ListNode prev = null;
        ListNode curr = second;
        ListNode next ;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode lHead = head;
        ListNode rHead = prev;

        while(rHead != null){
            ListNode leftNext = lHead.next;
            ListNode rightNext = rHead.next;

            lHead.next = rHead;
            rHead.next = leftNext;

            lHead = leftNext;
            rHead = rightNext;
        }
    }
}