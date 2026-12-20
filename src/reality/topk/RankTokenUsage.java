package reality.topk;

public class RankTokenUsage {
    /**
     * 1. 统计员工token 消耗量
     * 2. 基数排序
     * @param records
     * @param k
     * @return
     */
    public int[] rankTokenUsage(int[][] records, int k) {
        int maxId = 0;
        // 最大员工号
        for (int[] record : records) maxId = Math.max(maxId, record[0]);
        int[] totals = new int[maxId + 1];
        // 每个员工token消耗总量
        for (int[] record : records) totals[record[0]] += record[1];

        int[] ids = new int[records.length];
        // 员工数，最大token消耗量
        int size = 0, maxTotal = 0;
        // 员工号数组
        for (int employee = 1; employee <= maxId; employee++) {
            if (totals[employee] == 0) continue;
            ids[size++] = employee;
            maxTotal = Math.max(maxTotal, totals[employee]);
        }

        // 工号初始升序，从低位到高位每 10 位做一次降序稳定排序。
        final int bucketCount = 1024, digitMask = bucketCount - 1;
        int[] buffer = new int[size];
        for (int shift = 0; (maxTotal >>> shift) != 0; shift += 10) {
            int[] positions = new int[bucketCount];
            for (int i = 0; i < size; i++) positions[(totals[ids[i]] >>> shift) & digitMask]++;
            int start = 0;
            for (int digit = digitMask; digit >= 0; digit--) {
                int frequency = positions[digit];
                positions[digit] = start;
                start += frequency;
            }
            for (int i = 0; i < size; i++) {
                int employee = ids[i];
                int digit = (totals[employee] >>> shift) & digitMask;
                buffer[positions[digit]++] = employee;
            }
            int[] previous = ids;
            ids = buffer;
            buffer = previous;
        }
        return Arrays.copyOf(ids, Math.min(k, size));
    }
}
