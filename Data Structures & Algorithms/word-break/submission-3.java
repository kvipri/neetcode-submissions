class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        Boolean[] dp = new Boolean[s.length() + 1];
        Arrays.fill(dp, null);
        return solve(s , set, 0 , dp );
    }

    public boolean solve(String s , Set<String> set , int start,Boolean[] dp){
        if(start == s.length()) return true;

        if(dp[start]!= null){
            return dp[start];
        }

        for(int i = start ; i< s.length(); i++){
           String word = s.substring(start , i + 1);
           if(set.contains(word)){
            if(solve(s, set , i + 1 , dp)){
                dp[start] = true;
                return true;
            }
           }
        }
        dp[start]= false;
        return false;
    }
}
