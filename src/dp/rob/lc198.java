package dp.rob;

import java.util.Arrays;

public class lc198 {

    int result =0;
    int[] memory;
    public int rob(int[] nums) {
        memory =new int[nums.length];
        Arrays.fill(memory, -1);
        return rob(nums,0);

    }

    public int rob(int[] nums,int start){
        if(start >= nums.length){
            return 0;
        }
        if(memory[start] >= 0){
            return memory[start];
        }
        result = Math.max(rob(nums,start+1), nums[start]+ rob(nums,start+2));

        memory[start] = result;
        return result;
    }


    public int rob2(int[] nums) {
        int length =nums.length;
        int[] dp = new int[length+2];

        for(int i = length-1; i>=0 ; i--){
            dp[i] = Math.max(dp[i+1],nums[i]+dp[i+2]);
        }
        return dp[0];
    }

    public int rob3(int[] nums) {
        int length =nums.length;
        int dp_i_2 =0;
        int dp_i_1=0;
        int dp_i=0;

        for(int i = length-1; i>=0 ; i--){
            dp_i = Math.max(dp_i_1,nums[i]+dp_i_2);
            dp_i_2=dp_i_1;
            dp_i_1=dp_i;
        }
        return dp_i;
    }


}
