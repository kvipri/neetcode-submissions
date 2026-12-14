class Solution {
    public boolean isPalindrome(String s) {
        String str = "";

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch) || Character.isLetter(ch)){
                str =str + ch ;
            }
        }

        str = str.toLowerCase();

        int start = 0,end = str.length()-1;

        while(start <= end ){
            if(str.charAt(start)!= str.charAt(end)){
                return false;
            }
            start ++;end --;
        }

        return true;
    }
}
