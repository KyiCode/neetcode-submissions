class Solution {
    int houses;
    int[] nums;
    int[] memoFirst;
    int[] memoSecond;

    public int rob(int[] nums) {
        this.nums = nums;
        houses = nums.length;

        memoSecond = new int[houses];
        Arrays.fill(memoSecond, -1);
        memoFirst = new int[houses];
        Arrays.fill(memoFirst, -1);

        int takeFirst = nums[0] + dp(2, true);
        int noTakeFirst = dp(1, false);
        return Math.max(takeFirst, noTakeFirst);
    }

    public int dp(int index, boolean first) {
        if (index >= houses) {
            return 0;
        }
        int[] memo;
        if (first) {
            memo = memoFirst;
        } else {
            memo = memoSecond;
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
