package windows;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MaxSlidingWindow_lc239 {
    /**
     * 使用单调队列实现滑动窗口求最值
     *
     * @param nums
     * @param k
     * @return
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        MonoticQueue monoticQueue = new MonoticQueue();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i < k - 1) {
                monoticQueue.push(nums[i]);
            } else {
                monoticQueue.push(nums[i]);
                result.add(monoticQueue.getMax());
                monoticQueue.pop(nums[i - k + 1]);
            }
        }
        int[] arr = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            arr[i] = result.get(i);
        }
        return arr;
    }



}
