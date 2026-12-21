package list;

import java.util.LinkedList;
import java.util.PriorityQueue;

public class mergeKList_lc23 {

    /**
     * 采用优先级队列完成k队列排序
     * @param lists
     * @return
     */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) return null;
        PriorityQueue<ListNode> queue = new PriorityQueue<>(lists.length,(a,b)->(a.val-b.val));
        // 头节点加入
        for(ListNode head: lists){
            if(head != null){
                queue.add(head);
            }

        }
        ListNode result =new ListNode(-1);
        ListNode dummy= result;

        while (!queue.isEmpty()){
            ListNode node = queue.poll();
            result.next=node;
            if(node.next != null){
                queue.offer(node.next);
            }
            result =result.next;

        }
        return dummy.next;
    }
}
