class Solution {
    public String minWindow(String s, String t) {
        int n1 = s.length(),n2 = t.length();
        int freq[] = new int[255];
        String res ="";
        int required = n2,start = 0,minlen =Integer.MAX_VALUE,left = 0;
       
        for( char ch : t.toCharArray()){
            freq[ch] ++;
        }

        for(int right = 0 ; right < n1 ;right ++){
            char ch = s.charAt(right);

            if(freq[ch] > 0 ){
                required -- ;
            }

            freq[ch] --;

            while( required == 0 ){
                int len = right - left + 1;

                if( len < minlen ){
                    minlen = len ;
                    start = left;
                }   

                char leftchar = s.charAt(left);
                freq[leftchar] ++;

                if(freq[leftchar] > 0){
                    required ++;
                }  

                left ++;
            }
        }

        return minlen == Integer.MAX_VALUE ? "" : s.substring(start,start + minlen);
    }
}
