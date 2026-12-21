package array;

public class removeDuplicate_lc26 {

    /**
     * 釆用双指针， first 不重复的数组最后一位， second 进行遍历旧数组。
     * @param nums
     * @return
     */
    public int removeDuplicates(int[] nums) {
        int first=0;
        int second=0;
        while (second < nums.length){
            if(nums[first] == nums[second]){
                second++;
            }else {
                nums[++first] = nums[second];
                second++;
            }
        }
        return first;
    }
}
