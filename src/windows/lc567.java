package windows;

import java.util.HashMap;
import java.util.Map;

public class lc567 {
    public boolean checkInclusion(String s1, String s2) {

        int left =0; int right=0;
        Map<Character,Integer> target = new HashMap<>();
        Map<Character,Integer> window = new HashMap<>();
        int valid=0;
        for(char c : s1.toCharArray()){
            target.merge(c,1,Integer::sum);
        }


        while(right < s2.length()){
            char rc = s2.charAt(right);
            if(target.containsKey(rc)){
                window.merge(rc,1,Integer::sum);
                if(window.get(rc).equals(target.get(rc))){
                    valid++;
                }
            }
            right++;

            while(right -left >= s1.length()){
                if(valid == target.size()){
                    return true;
                }
                char lc = s2.charAt(left);
                if(target.containsKey(lc)){
                    if(window.get(lc).equals(target.get(lc))){
                        valid--;
                    }
                    window.put(lc,window.get(lc)-1);
                }
                left++;
            }


        }
        return false;
    }
}
