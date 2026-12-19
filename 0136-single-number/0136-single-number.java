class Solution {
    public int singleNumber(int[] nums) {
        int balance = nums[0];
        for(int i = 1; i < nums.length; i++) {
            balance = balance ^ nums[i];
        }
        return balance;
    }
}