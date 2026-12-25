package list;

public class DeleteDuplicates_lc82 {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0,head);
        ListNode current = dummy;

        while (current.next != null && current.next.next != null) {
            if (current.next.val == current.next.next.val) {
                int x = current.next.val;
                while (current.next != null && current.next.val == x){
                    current=current.next;
                }
            }else {
                current=current.next;
            }

        }
        return dummy.next;
    }
}
