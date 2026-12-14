class Solution {
    public String longestPalindrome(String s) {
        int n = s.length() ;
        int startind =0 ;int len =0 ;
        int maxlen = Integer.MIN_VALUE;
       for (int i = 0; i < n; i++) {
            int odd = expand(s, i, i);
            int even = expand(s, i, i + 1);
            len = Math.max(odd, even);

            if(len > maxlen){
                maxlen = len ;
                startind = i - (len-1)/2;
            }
        }
        return s.substring(startind , startind + maxlen);

    }

   int expand(String s, int left, int right) {

    while (left >= 0 && right < s.length()
           && s.charAt(left) == s.charAt(right)) {

        left--;
        right++;
    }

    return right - left - 1;
}
}
