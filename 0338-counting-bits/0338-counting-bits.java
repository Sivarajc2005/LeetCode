class Solution {
    public int[] countBits(int n) {
        int[] sol = new int[n+1];
        for(int i =0; i < n+1; i++) {
            int temp = i;
            int bit = 0;
            while(temp != 0) {
                temp = temp & (temp - 1);
                bit++;
            }
            sol[i] = bit;
        }
        return sol;
    }
}