class Solution {
    public int reverseBits(int n) {
         n = ((n & 0xffff0000) >>> 16) | ((n & 0x0000ffff) << 16);
    // Swap adjacent 8-bit blocks (bytes)
    n = ((n & 0xff00ff00) >>> 8)  | ((n & 0x00ff00ff) << 8);
    // Swap adjacent 4-bit blocks (nibbles)
    n = ((n & 0xf0f0f0f0) >>> 4)  | ((n & 0x0f0f0f0f) << 4);
    // Swap adjacent 2-bit blocks
    n = ((n & 0xcccccccc) >>> 2)  | ((n & 0x33333333) << 2);
    // Swap adjacent individual bits
    n = ((n & 0xaaaaaaaa) >>> 1)  | ((n & 0x55555555) << 1);
    return n;
    }
}
