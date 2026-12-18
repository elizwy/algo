package sort;

import java.util.Arrays;

public class odd {
    public int[] sortArr(int[] nums) {

        int[] odd = new int[nums.length / 2];
        int[] even = new int[nums.length / 2];
        int oddIndex = 0;
        int evenIndex = 0;

        for (int i : nums) {
            if (i % 2 == 0) {
                even[evenIndex] = i;
                evenIndex++;
            } else {
                odd[oddIndex] = i;
                oddIndex++;
            }
        }
        Arrays.sort(odd);
        Arrays.sort(even);

        for (int i = 0; i < nums.length; ) {
            int i1 = i / 2;
            nums[i] = even[i1];
            nums[i + 1] = odd[i1];
            i= i+2;
        }

        return nums;

    }
}
