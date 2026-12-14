class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        Map<Character,String>map = new HashMap<>();

        if(digits.length() <1){
            return res;
        }

        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        // List<String> list = new ArrayList<>();

        // for(char ch : digits.toCharArray()){
        //    list.add(map.get(ch));
        // }
         helper(digits, res,map, new StringBuilder(), 0);
        
        return res;
    }

    public void helper(String digits , List<String> res , Map<Character,String>map, StringBuilder sb , int i){


        if( i == digits.length()){
            res.add(sb.toString());
            return;
        }

        String s = map.get(digits.charAt(i));

            for(char ch : s.toCharArray()){
                sb.append(ch);
                helper(digits, res, map , sb , i + 1 );

                sb.deleteCharAt(sb.length() - 1);
            }
    }
}
