package stack;

import java.util.Stack;

public class NextGreaterElements2_lc503 {

    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int n =nums.length;
        int[] result = new int[n];
        for (int i = 2 * n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() < nums[i % n]) {
                stack.pop();
            }
            result[i % n] = stack.isEmpty() ? 0 : stack.peek();
            stack.push(nums[i%n]);
        }
        return result;
    }
}
