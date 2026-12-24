package list;

import java.util.PriorityQueue;

public class MergeKLists_lc23 {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(0);

        PriorityQueue<ListNode> queue = new PriorityQueue<>(lists.length,(a, b) -> (a.val - b.val));
        for (ListNode head : lists) {
            if(head != null){
                queue.offer(head);
            }

        }
        ListNode head = queue.poll();
        queue.offer(head.next);
        dummy.next=head;

        while (!queue.isEmpty()){
           ListNode node =queue.poll();
           if(node.next !=null){
               queue.offer(node.next);
           }
           head.next=node;
           head=node;
        }
        return dummy.next;
    }
}
