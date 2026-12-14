class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>ans = new ArrayList<>();
        helper(ans , n , new StringBuilder(),0,0 );

        return ans;
    }

    public void helper(List<String>ans , int n, StringBuilder sb, int open , int close){

        if(sb.length() == 2*n ){
            ans.add(sb.toString());
            return;
        }

    if( open < n){
        sb.append('(') ;
        helper(ans , n , sb , open + 1 , close );
        sb.deleteCharAt(sb.length() - 1);
    }

    if(close < open){
        sb.append(')');
        helper(ans , n , sb , open , close + 1 );
        sb.deleteCharAt(sb.length() - 1);
    }
    }
}
