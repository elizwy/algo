package sort;

import java.util.*;

public class AiToken {
    public int[] rankTokenUsage(int[][] records, int k) {
       HashMap<Integer,Integer> map = new HashMap<>();
       // 汇总
        for (int i = 0; i < records.length; i++) {
            int empId = records[i][0];
            int tokens = records[i][1];
            map.merge(empId,tokens,Integer::sum);
        }

        // 排名
        TreeMap<Integer, TreeSet<Integer>> reverse = new TreeMap<>();
        for(Integer empId:map.keySet()){
            int tokens = map.get(empId);
            if(reverse.containsKey(tokens)){
                reverse.get(tokens).add(empId);
            }else {
                TreeSet<Integer> set = new TreeSet<>();
                set.add(tokens);
                reverse.put(tokens,set);
            }
        }

        List<Integer> result = new ArrayList<>();
        // 得到结果
        for (Integer token : reverse.keySet()){
            result.addAll(new ArrayList<Integer>(reverse.get(token)));
        }
        return null;


    }
}
