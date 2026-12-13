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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode groupprev = dummy;
        while (true) {
            // check if the k nodes are available
            ListNode kth = groupprev;
            for (int i = 0; i < k; i++) {
                kth = kth.next;
                if(kth == null){
                    return dummy.next;
                }
            }
            // now reverse the k group linkedlist
            ListNode groupNext = kth.next;
            ListNode gtail = groupprev.next ;
            ListNode ghead = kth;
            ListNode prev = groupprev.next ;
            ListNode curr = groupprev.next.next;
            while(curr != groupNext){
                ListNode next = curr.next;
                curr.next = prev ;
                prev = curr;
                curr = next ;
            }

            groupprev.next = ghead;
            gtail.next = groupNext;
            groupprev = gtail;
        }
    }
}
