class Solution {
    public ListNode middleNode(ListNode head) {

        int size = 0;
        ListNode current = head;

        while (current != null) {
            size++;
            current = current.next;
        }

        int mid = size / 2;

        current = head;

        while (mid != 0) {
            current = current.next;
            mid--;
        }

        return current;
    }
}