public class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // a placeholder node so removing the head needs no special case
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        // move fast n + 1 steps ahead, so the gap between the pointers is n nodes
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // move both until fast runs off the end
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // slow is now just before the node to remove
        slow.next = slow.next.next;

        return dummy.next;
    }
}