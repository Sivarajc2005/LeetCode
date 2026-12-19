class Solution {
    public int reverseBits(int n) {
        int sol = 0;
        for(int i = 0; i < 31; i++) {
            int temp = n;
            if(((temp >> i) & 1) != 0) {
                sol = sol | (1 << (31 - i));
            }
        }
        return sol;
    }

}