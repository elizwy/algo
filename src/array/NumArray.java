package array;

/**
 * 前缀和 _lc303
 */
public class NumArray {
    // 前缀和数组
    int[] sumArray;

    public NumArray(int[] nums) {
        sumArray = new int[nums.length + 1];
        for (int i = 1; i < nums.length + 1; i++) {
            sumArray[i] = sumArray[i - 1] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return sumArray[right] - sumArray[left - 1];
    }
}
