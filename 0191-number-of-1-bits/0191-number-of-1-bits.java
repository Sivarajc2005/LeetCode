class Solution {
    public int hammingWeight(int n) {
        int sol = 0;
        while(n != 0) {
            if((n&1) != 0) {
                sol++;
            }
            n = n >> 1;
        }
        return sol;
    }
}