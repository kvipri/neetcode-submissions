class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r = 0, n = s.length(),current_length =0,max_length = 0;
        Map<Character,Integer> map = new HashMap<>();

        while( r < n ){
            char ch = s.charAt(r);
            //making sure occurrence is within window (left pointer must never move backward)
            if( map.containsKey(ch) && map.get(ch) >= l){
                l = map.get( ch) + 1;
            }

            map.put( ch , r );

            current_length = r - l + 1;
            max_length = Math.max(max_length, current_length);

            r++;
        }

        return max_length;
    }
}
