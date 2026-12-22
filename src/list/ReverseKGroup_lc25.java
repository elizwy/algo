package list;

public class ReverseKGroup_lc25 {

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode pre = dummy;


        while (head != null) {
            // 判断可以启动k组反转
            ListNode tail = head;
            for (int i = 0; i < k; ++i) {
                tail = tail.next;
                if (tail == null) {
                    return dummy.next;
                }
            }
            ListNode nextHead = tail.next;

            ListNode[] reverse = reverse(head, tail);
            head = reverse[0];
            tail = reverse[1];

            pre.next=head;
            tail.next= nextHead;
            pre=tail;
            head=nextHead;

        }
        return dummy.next;

    }

    private ListNode[] reverse(ListNode head, ListNode tail) {
        ListNode pre = tail.next;
        ListNode p= head;

        while (pre != tail){
            ListNode next = p.next;
            p.next = pre;

            pre=p;
            p=next;
        }

        return new ListNode[]{tail, head};
    }
}
