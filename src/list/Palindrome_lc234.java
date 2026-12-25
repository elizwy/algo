package list;

/**
 * 方法一： 构建一个反转链表，然后对比
 * 方法二： 将值存入数组中，然后启用双指针对比
 * 方法三： 递归后序遍历，实现指针从尾部到头部访问
 */
public class Palindrome_lc234 {
    ListNode left;
    boolean res =true;

    public boolean isPalindrome(ListNode head) {
        left = head;
        travrse(head);
        return res;
    }

    private void travrse(ListNode right) {
        if (right == null) return;
        travrse(right.next);
        if (left.val != right.val) {
            res = false;
        }
        left = left.next;

    }
}
