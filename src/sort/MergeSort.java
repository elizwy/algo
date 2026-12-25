package sort;

import java.util.ArrayList;
import java.util.List;

/**
 * 桶排序，滑动窗口
 */
public class MergeSort {
    public String mergeStations(int n, String stations) {
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int[] nums = new int[26];
        for (char s : stations.replace(" ", "").toCharArray()) {
            if (nums[alpha.indexOf(s)] != 1) {
                nums[alpha.indexOf(s)] = 1;
            }
        }
        int left = -1;
        int right = 0;
        List<String> result = new ArrayList();
        while (right < nums.length) {

            if(nums[right] == 1){
                if(left == -1){
                    left =right;
                }
            }else if(nums[right] != 1 && left !=-1) {
                if (right - left < 3) {
                    for(int i =left; i<right;i++){
                        result.add(alpha.charAt(left) + "");
                    }
                } else {
                    result.add(alpha.charAt(left) + "-" + alpha.charAt(right-1));
                }
                left = -1;
            }
            right++;

        }
        if(left != -1 && left != right){
            if (right - left < 3) {
                for(int i =left; i<right;i++){
                    result.add(alpha.charAt(left) + "");
                }
            } else {
                result.add(alpha.charAt(left) + "-" + alpha.charAt(right-1));
            }
        }
        return String.join(",",result);
    }

    public static void main(String[] args) {
        MergeSort mergeSort = new MergeSort();
        mergeSort.mergeStations(6,"Z Y X A C B");
    }
}
