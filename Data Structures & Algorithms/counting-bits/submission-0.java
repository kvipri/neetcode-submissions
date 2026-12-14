class Solution {
    public int[] countBits(int n) {
        int res[] = new int[n + 1];
        for(int i = 0 ; i<= n ; i++){
            res[i] = count(i);
        }
        return res;
    }

    private int count(int i){
        int c = 0 ;
        while( i > 0 ){
            i = i & ( i - 1 );
            c ++;
            i = i / 2 ;
        }
        return c;
    }
}
