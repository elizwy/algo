package sort;

public class CountingSort {
    /**
     * 1. 统计频率
     * 2. 累加频率
     * 3. 构建有序列表
     * @param nums
     * @return
     */
    public int[] sortArray(int[] nums) {
        int maxId=0;
        maxId = getMaxId(nums, maxId);
        // 构建频率数组
        int[] frequency = new int[maxId+1];

        // 统计频率
        for (int i : nums){
            frequency[nums[i]]++;
        }

        // 累加频率，得到排序列表中位置结束信息
        for(int i =1;i<frequency.length;i++){
            frequency[i] += frequency[i-1];
        }

        // 构建有序列表
        int start=0;
        int[] output = new int[nums.length];
        for (int i = 0; i < output.length; ) {
            while (frequency[i]>0) {
                output[start++] =i;
                frequency[i] --;
            }
        }
        return output;

    }

    private static int getMaxId(int[] nums, int maxId) {
        for (int i : nums){
            if(nums[i] > maxId){
                maxId = nums[i];
            }
        }
        return maxId;
    }
}
