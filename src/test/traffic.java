package test;

public class traffic {

    int size;

    public int[] calculateWaitTime(int R, int W, String[] directs, int[] arrivalTime) {
        size = directs.length;
        int[] answer = new int[2];
        // 方向指针
        int e = 0;
        int w = 0;
        int s = 0;
        int n = 0;
        int firstTime = -1;
        int cycle = 0;


        while (e < size || w < size || s < size || n < size) {
            //1. 南北方向
            for (int i = 0; i < R; i++) {
                // 南
                //找该方向的车
                s = findDirect(directs, s, "S");
                //尝试通行
                if (s < size && arrivalTime[s] <= i + cycle * (R + W)) {
                    s++;
                    answer[1] = arrivalTime[s] + 1;
                    if (firstTime == -1) {
                        firstTime = arrivalTime[s];
                    }
                }


                n = findDirect(directs, n, "N");
                //尝试通行
                if (n < size && arrivalTime[n] <= i + cycle * (R + W)) {
                    n++;
                    answer[1] = arrivalTime[n] + 1;
                    if (firstTime == -1) {
                        firstTime = arrivalTime[n];
                    }
                }
            }
            if (cycle * (R + W) <= firstTime && firstTime <= (cycle + 1) * (R + W)) {
                answer[0] += R - firstTime + 1;
            } else {
                answer[0] += R;
            }
            //2. 东西方向
            for (int i = 0; i < W; i++) {

                e = findDirect(directs, e, "E");
                //尝试通行
                if (e < size && arrivalTime[e] <= i + cycle * (R + W) + R) {
                    e++;
                    answer[1] = arrivalTime[e] + 1;
                    if (firstTime == -1) {
                        firstTime = arrivalTime[e];
                    }
                }


                w = findDirect(directs, w, "W");
                //尝试通行
                if (w < size && arrivalTime[w] <= i + cycle * (R + W) + R) {
                    size--;
                    w++;
                    answer[1] = arrivalTime[w] + 1;
                    if (firstTime == -1) {
                        firstTime = arrivalTime[w];
                    }
                }
            }
            if (cycle * (R + W) <= firstTime && firstTime <= (cycle + 1) * (R + W)) {
                answer[0] += W - firstTime + 1;
            } else {
                answer[0] += W;
            }
            cycle++;

        }
        return answer;

    }

    public int findDirect(String[] directs, int index, String targetDirect) {
        while (index < size && !directs[index].equals(targetDirect)) {
            index++;
        }
        return index;
    }


    public int[] calculateWaitTime2(int R, int W, String[] directs, int[] arrivalTime) {
        int cycle = R + W;
        java.util.Map<String, Integer> next = new java.util.HashMap<>();
        for (String key : new String[]{"E", "W", "S", "N"}) next.put(key, 0);
        for (int index = 0; index < directs.length; index++) {
            int time = Math.max(arrivalTime[index], next.get(directs[index]));
            int phase = time % cycle;
            boolean eastWest = directs[index].equals("E") || directs[index].equals("W");
            if (eastWest && phase < R)
                time += R - phase;
            else if (!eastWest && phase >= R) time += cycle - phase;
            next.put(directs[index], time + 1);
        }
        int last = java.util.Collections.max(next.values());
        return new int[]{last - arrivalTime[0], last};
    }
}
