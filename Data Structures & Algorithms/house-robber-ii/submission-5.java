class Solution {
    int houses;
    int[] nums;
    int[] memo;

    public int rob(int[] nums) {
        this.nums = nums;
        houses = nums.length;

        memo = new int[houses];
        Arrays.fill(memo, -1);


        int takeFirst = nums[0] + dp(2, true);
        Arrays.fill(memo, -1);
        int noTakeFirst = dp(1, false);
        return Math.max(takeFirst, noTakeFirst);
    }

    public int dp(int index, boolean first) {
        if (index >= houses) {
            return 0;
        }
      
        // 000 001 010 011 100 101 110 111
        // 000 001 010 100 

        if (index == houses - 1 && first == true) {
            return 0;
        }

        if (memo[index] != -1) {
            return memo[index];
        }

        int curr = nums[index];
        int dontTake = dp(index + 1, first);
        int take = curr + dp(index + 2, first);

        return memo[index] = Math.max(dontTake, take);
        



    }
}
