class Solution {
    public int countSubstrings(String s) {
        int n = s.length();
        int count =0;
        for(int i =0 ;i<n;i++){
            int odd = expand(s, i ,i);
            int even = expand(s, i, i+1);
            count += even + odd ;
        }
        return count ;
    }

    public int expand(String s ,int start, int end){
        int count =0;
        while(start >= 0 && end <= s.length() -1 && s.charAt(start) == s.charAt(end)){
            start --;
            end ++ ;
            count ++;
        }

        return count ;
    }
}
