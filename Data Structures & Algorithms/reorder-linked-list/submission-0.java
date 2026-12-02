class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null)
            return;

        ListNode fast = head.next;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode curr = slow.next;
        slow.next = null;
        ListNode prev = null;

        while (curr != null) {
            ListNode l1 = curr.next;
            curr.next = prev;
            prev = curr;
            curr = l1;
        }

        ListNode first = head;
        curr = prev;

        while (curr != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = curr.next;

            first.next = curr;
            curr.next = temp1;

            first = temp1;
            curr = temp2;
        }
    }
}