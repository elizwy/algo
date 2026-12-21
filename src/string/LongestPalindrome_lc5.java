package string;

public class LongestPalindrome_lc5 {
    /**
     * 中心双指针扩散
     * @param s
     * @return
     */
    public String longestPalindrome(String s) {
        String result="";
        for (int i = 0; i < s.length(); i++) {
            //奇数扩散
            String s1 =palindrome(s,i,i);
            //偶数扩散
            String s2 = palindrome(s,i,i+1);

            result = result.length() > s1.length() ? result : s1;
            result = result.length() > s2.length() ? result : s2;

        }
        return result;
    }

    public String palindrome(String s, int l, int r){
        while (l>=0 && r <s.length() && s.charAt(l) == s.charAt(r)){
                l--;
                r++;
        }
        return s.substring(l+1,r);
    }
}
