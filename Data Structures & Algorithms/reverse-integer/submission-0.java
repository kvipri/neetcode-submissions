class Solution {
    public int reverse(int x) {
        int rem, x1 = x, s = 0;
        while( x1!= 0 ){
            rem = x1 % 10 ;
            if (s > Integer.MAX_VALUE / 10 ||
                (s == Integer.MAX_VALUE / 10 && rem > 7)) {
                return 0;
            }

            if (s < Integer.MIN_VALUE / 10 ||
                (s == Integer.MIN_VALUE / 10 && rem < -8)) {
                return 0;
            }
            s = rem + 10*s ;
            x1 = x1 /10;
        }
        return  s;
    }
}
