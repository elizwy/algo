package test;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateRange {
    public long calculateRange(double capacity, double efficiency, int type) {
        // 1. 修正容量
        long fixedCapacity = fixCapacity(capacity);
        //2. 计算理论续航
        long distance = calculateTheoryDistance(fixedCapacity, efficiency);
        //3. 总体损耗系统
        long rate = rateByRange(type);
        //4. 最终续航
        long result = (distance * rate + 5000000) / 1000000;

        return result;

    }

    private long rateByRange(int type) {
        int[] rate = new int[]{100, 92, 85};
        return rate[type] * 956;
    }

    /**
     *
     * @param fixedCapacity
     * @return
     */
    private long calculateTheoryDistance(long fixedCapacity, double efficiency) {
       return BigDecimal.valueOf(fixedCapacity * 100)
                .divide(BigDecimal.valueOf(efficiency), 0, RoundingMode.HALF_UP).longValueExact();

    }

    /**
     * 分阶梯： Math.max(0, Math.min(total,toper) -lower)
     *
     * @param capacity
     * @return
     */
    private long fixCapacity(double capacity) {
        long c = (long) capacity;
        return Math.max(0, Math.min(c, 80)) * 95 + Math.max(0, Math.min(c, 160) - 80) * 98 +
                Math.max(0, Math.min(c, Integer.MAX_VALUE) - 160) * 100;
    }
}
