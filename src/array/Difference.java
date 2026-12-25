package array;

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