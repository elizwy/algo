package array;

/**
 * 采用差分数组
 */
public class CorpFlightBookings_lc1109 {

    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] nums = new int[n];
        Difference difference = new Difference(nums);
        for(int[] booking : bookings){
            int start = booking[0]-1;
            int end = booking[1]-1;
            int val = booking[2];
            difference.increment(start,end,val);
        }
        return difference.result();
    }

    class Difference {
        int[] difference;


        Difference(int[] nums) {
            difference = new int[nums.length];
            difference[0] = 0;
            for (int i = 1; i < nums.length; i++) {
                difference[i] = nums[i] - nums[i - 1];
            }
        }

        public void increment(int start, int end, int val) {
            difference[start] += val;
            if (end + 1 < difference.length) {
                difference[end + 1] -= val;
            }
        }

        public int[] result(){
            int[] res = new int[difference.length];
            res[0] = difference[0];
            for (int i = 1; i < difference.length; i++) {
                res[i] = res[i-1] + difference[i];
            }
            return res;
        }
    }
}
