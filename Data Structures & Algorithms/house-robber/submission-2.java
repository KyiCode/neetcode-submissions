class Solution {
    int[] memo;
    int[] nums;
    
    public int rob(int[] nums) {
        this.nums = nums;
        memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return dp(nums.length - 1);
    }

    public int dp(int index) {
        if (index < 0) {
            return 0;
        }
        if (memo[index] > -1) {
            return memo[index];
        }

        int take = dp(index - 2) + nums[index];
        int noTake = dp(index - 1);

        int result = Math.max(take, noTake);
        memo[index] = result;
        return result;
    }
}
