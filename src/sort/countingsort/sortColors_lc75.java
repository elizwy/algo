package sort.countingsort;

public class sortColors_lc75 {
    /**
     * 1. 统计频率
     * 2. 构建数组
     * @param nums
     */
    public void sortColors(int[] nums) {
        int[] total = new int[3];
        for(int i : nums){
            total[i]++;
        }

        int index=0;
        for (int i = 0; i < 3; i++) {
            while (total[i]>0){
                nums[index] = i;
                index++;
                total[i]--;
            }
        }
    }
}
