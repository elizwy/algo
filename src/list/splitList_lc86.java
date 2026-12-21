package list;

public class splitList_lc86 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * 两个大小链表进行合并
     * @param head
     * @param x
     * @return
     */
    public ListNode partition(ListNode head, int x) {
        ListNode lastNode = new ListNode(-1);
        ListNode dummy = lastNode;
        ListNode pre = dummy;
        ListNode current = head;
        lastNode.next=head;

        while (current !=null){
            if(current.val < x){
                if (pre == lastNode) {
                    // 当前节点已经在正确的位置
                    lastNode = current;
                    pre = current;
                    current = current.next;
                    continue;
                }
                ListNode node = current;
                pre.next=current.next;
                current = current.next;
                node.next=lastNode.next;
                lastNode.next =node;
                lastNode=node;
            }else{
                pre=current;
                current=current.next;

            }
        }
        return dummy.next;
    }
}
