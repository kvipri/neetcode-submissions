class Solution {
    public int[] countBits(int n) {
        int res[] = new int[n + 1];
        /*
        - i >> 1 shifts the bits right by one position, equivalent to integer division by 2.
- i & 1 tells you whether the last bit is 1 or 0.
- Therefore, res[i] = res[i / 2] + (i % 2).
For example, 5 is 101 in binary. Its count is res[2] + 1 = 1 + 1 = 2.*/

        for(int i = 0 ; i<= n ; i++){
            res[ i ] = res[ i >> 1 ] + ( i & 1);
        }
        return res;
    }
}
