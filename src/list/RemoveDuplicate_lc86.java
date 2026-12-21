package list;

public class RemoveDuplicate_lc86 {

    /**
     * 采用双指针
     * @param head
     * @return
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode pre = head;
        ListNode current =head;

        while (current !=null){
            if(pre.val != current.val){
                pre.next =current;
                pre=current;
            }
            current =current.next;
        }
        pre.next=null;
        return head;
    }
}
