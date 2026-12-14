class Solution {
    //encode list of strings to single string length#string
    public String encode(List<String> strs) {
       StringBuilder sb = new StringBuilder();

       for(String str : strs){
        sb.append(str.length()).append('#').append(str);
       }

       return sb.toString();
    }


    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
int i = 0;
int length = str.length();
        while(i < length){
           int delimiterIndex = str.indexOf('#', i);
            int stringLength = Integer.parseInt(str.substring(i,delimiterIndex));
            int stringStartIndex = delimiterIndex + 1;
            int stringEndIndex = stringStartIndex + stringLength;
            res.add(str.substring(stringStartIndex,stringEndIndex));
        i = stringEndIndex;
        }
        return res;
    }
}
