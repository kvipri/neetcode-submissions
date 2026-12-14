class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxlen = 0,maxfreq = 0;
        int i =0 ,j  ;
        int []freq = new int[26];

        for( j = 0 ; j < n ; j ++){
            freq[s.charAt(j) - 'A'] ++;

            maxfreq= Math.max(maxfreq, freq[s.charAt(j) - 'A']);
            
            while((j - i + 1) - maxfreq > k){
                freq[s.charAt(i) - 'A'] --;
                i ++  ;
            }

            maxlen = Math.max(maxlen, (j - i + 1));
        }
        return maxlen;
    }
}
