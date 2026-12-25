package decimal;

import java.util.ArrayList;

public class transfer {

    public String digitConvert(String num, String sourceDigits, String targetDigits) {

        ArrayList<Integer> digits =new ArrayList<>();
        for (int i = 0; i < num.length(); i++) {
            digits.add(sourceDigits.indexOf(num.charAt(i)));
        }

        boolean zero =true;
        for (int d:digits) {
            if(d !=0){
                zero=false;
            }
        }
        if(zero){
            return targetDigits.substring(0,1);
        }
        StringBuilder answer = new StringBuilder();
        int sourceLength = sourceDigits.length();
        int targetLength = targetDigits.length();
        while (!digits.isEmpty()){
            ArrayList<Integer> quoitent =new ArrayList<>();
            int remainder =0;
            for(int data : digits){
                int current = remainder * sourceLength + data;
                int value = current / targetLength;
                if(value >0 || !quoitent.isEmpty()){
                    quoitent.add(value);
                }
                remainder = current % targetLength;
            }
            answer.append(targetDigits.charAt(remainder));
            digits = quoitent;
        }
        return answer.reverse().toString();


    }
}
