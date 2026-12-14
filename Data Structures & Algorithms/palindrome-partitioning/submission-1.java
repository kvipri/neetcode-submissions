class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();

        helper(s,  ans , new ArrayList<>(),0);

        return ans ;
    }

    public void helper(String s,  List<List<String>> ans,List<String>res, int i){

        if(i == s.length()){
            ans.add(new ArrayList<>(res));
            return;
        }

        for(int next = i ; next < s.length() ;next ++){
            if(isPalindrome(s, i ,next )){
                res.add(s.substring(i , next + 1));

                helper(s , ans , res , next + 1 );

                res.remove(res.size() - 1);
            }
        }
    }
    private boolean isPalindrome(String s,int start, int end){
    
        while(start <= end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start ++ ;
            end --;
        }
        return true;
    }
}
