public class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next; // save the rest of the list
            current.next = prev;          // point this node backward
            prev = current;               // move prev forward
            current = next;               // move current forward
        }

        return prev;
    }
}