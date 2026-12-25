package windows;

public class FirstAnomalousCommit {

    /**
     * 代码仓库按时间顺序记录了若干次代码提交及其对应的性能评分，分别由等长数组 commits（提交编号，严格递增、允许跳号）和 performanceScores（对应性能分数）给出。
     * 现按记录下标从头向后依次检查每一个恰好包含 w 条相邻记录的连续窗口 [i, i + w - 1]：
     * 如果窗口内最高性能分数减去最低性能分数严格大于 threshold（即 max - min > threshold），则判定该窗口出现性能异常。
     *
     * @param commits
     * @param performanceScores
     * @param w
     * @param threshold
     * @return
     */
    public int firstAnomalousCommit(
            int[] commits,
            int[] performanceScores,
            int w,
            int threshold) {
        MonoticQueue window = new MonoticQueue();

        for (int i = 0; i < performanceScores.length; i++) {
            if (i < w - 1) {
                window.push(performanceScores[i]);
            } else {
                window.push(performanceScores[i]);
                if (window.getMax() - window.getMin() > threshold) {
                    return commits[i];
                }
                window.pop(performanceScores[i - w + 1]);
            }
        }
        return -1;

    }
}
