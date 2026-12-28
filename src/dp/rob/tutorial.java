package dp.rob;

/**
 *
 */
public class tutorial {
    public int solve(int n, int[] s, int[] e, int[] p) {
        quickSort(s, e, p, 0, n - 1);
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int start = s[i - 1];
            int profit = p[i - 1];

            int left = 0, right = i - 1;
            while (left < right) {
                int mid = left + (right-left)/2;
                if(e[mid] <= start){
                    left = mid+1;
                }else {
                    right =mid;
                }
            }
            dp[i] = Math.max(dp[i-1],dp[left]+profit);
        }
        return dp[n];
    }

    private void quickSort(int[] s, int[] e, int[] p, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        int pivot = e[mid];
        int i = left, j = right;
        while (i <= j) {
            while (e[i] < pivot) i++;
            while (e[j] > pivot) j--;
            if (i <= j) {
                int tmp = e[j];
                e[j] = e[i];
                e[i] = tmp;

                tmp = s[j];
                s[j] = s[i];
                s[i] = tmp;

                tmp = p[j];
                p[j] = p[i];
                p[i] = tmp;
            }
        }
        quickSort(s, e, p, left, j);
        quickSort(s, e, p, i, right);

    }


}
