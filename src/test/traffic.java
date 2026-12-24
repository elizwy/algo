package test;

/**
 * 资源调度模型。 识别资源与约束
 * 1. 解决资源竞争问题
 * 2. 解决周期性限制问题
 * 3. 更新资源状态
 */
public class traffic {

    int size;


    public int[] calculateWaitTime(int R, int W, String[] directs, int[] arrivalTime) {
        int cycle = R + W;
        int[] lastLeave = new int[4];
        int maxLeave = 0;
        for (int index = 0; index < directs.length; index++) {
            String direction = directs[index];
            int dir = "EWSN".indexOf(directs[index]);
            // 1. 考虑自身到达时间和前车离开时间
            int start = Math.max(arrivalTime[index], lastLeave[dir]);
            // 2. 计算当前时间在周期中的位置
            int offset = start % cycle;

            // 3. 根据红绿灯调整开始时间
            if ((direction.equals("E") || direction.equals("W")) && offset < R) {
                start += R - offset;
            } else if ((direction.equals("S") || direction.equals("N")) && offset >= R) {
                start += cycle - offset;
            }

            // 4. 更新当前车道离开时间
            lastLeave[dir] = start + 1;
            // 5. 更新全局最晚离开时间
            maxLeave = Math.max(lastLeave[dir], maxLeave);
        }
        // 6. 计算总耗时
        int totalTime = maxLeave - arrivalTime[0];
        return new int[]{totalTime, maxLeave};
    }
}
