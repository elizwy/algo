package windows;

import java.util.HashMap;
import java.util.Map;

public class lc76 {
    public String minWindow(String s, String t) {

        Map<Character,Integer> target = new HashMap<>();
        Map<Character,Integer> window = new HashMap<>();
        for(char c : t.toCharArray()){
           target.merge(c,1,Integer::sum);
        }

        int left=0; int right=0;
        int valid=0;
        int start=0; int len = Integer.MAX_VALUE;

        while (right <= s.length()){
            char c = s.charAt(right);
            right++;
            // 扩大窗口
            if(target.containsKey(c)){
                window.merge(c,1,Integer::sum);
                if(window.get(c).equals(target.get(c))){
                    valid++;
                }
            }

            // 缩小窗口
            while (valid == target.size()){

                if(right-left < len){
                    start = left;
                    len = right-left;
                }
                char lc = s.charAt(left);
                if(target.containsKey(lc)){
                    if(window.get(lc).equals(target.get(lc))){
                        valid--;
                    }
                    window.put(lc,window.get(lc)-1);

                }
                left++;

            }
        }
        return len == Integer.MAX_VALUE ? "" :s.substring(start,start+len);

    }
}
