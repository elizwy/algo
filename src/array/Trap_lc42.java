package array;

public class Trap_lc42 {
    /**
     * 1. 暴力解法： 求出每根柱子能装多少水， min[左边最高,右边最高] - 该柱子自身高度
     * 2. 采用备忘录，记录下每根柱子看到的左边最高，右边最高。
     * 这样一根柱子左边最高 = max ( l_max[i-1], height[i]),一根柱子右边最高= max ( r_max[i+1], height[i]))
     * 3. 双指针，对应一个柱子来说，只需要考虑左边最高或右边最高的一个情况就行， 当lmax < rmax, 说明lmax 就能做决定了，lmax> rmax时，
     * 这根柱子只受右边最高度决定
     *
     * @param height
     * @return
     */
    public int trap(int[] height) {
        if(height.length ==0) return 0;
        int left = 0, right = height.length - 1;
        int lmax = height[0];
        int rmax = height[height.length - 1];
        int result = 0;
        while (left <= right) {
            if (lmax < rmax) {
                lmax = Math.max(lmax, height[left]);
                result += lmax - height[left];
                left++;
            } else {
                rmax = Math.max(rmax, height[right]);
                result += rmax - height[right];
                right--;
            }
        }
        return result;
    }
}
