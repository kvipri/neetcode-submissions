class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i ,j,n= s.length();
// slinding window(l,r ..l to r is the answer) + hashmap ( char and previously seen index)/ hashset (better)

    int l = 0, r= 0, max =0;
    Set<Character> set = new HashSet<>();

    while( r < n ){
        if(set.contains(s.charAt(r))){
            set.remove(s.charAt(l));
            l ++ ;
        }else{
            set.add(s.charAt(r));
            r ++;
            max = Math.max(set.size(), max);
        }
    }
    return max;
       
    }
}
