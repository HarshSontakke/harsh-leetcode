class Solution {
    private static final int MAX = 10_000_000;
    private static final boolean[] composite = new boolean[MAX + 1];

    static {                                  
        composite[0] = composite[1] = true;
        for (int p = 2; (long) p * p <= MAX; p++)
            if (!composite[p])
                for (int m = p * p; m <= MAX; m += p) composite[m] = true;
    }

    public int longestGoodSubsequence(int[] nums) {  
        int n = nums.length, best = 1;
        int[] dp = new int[n];
        for (int j = 0; j < n; j++) {
            dp[j] = 1;
            for (int i = 0; i < j; i++)
                if (!composite[Math.abs(nums[j] - nums[i])])
                    dp[j] = Math.max(dp[j], dp[i] + 1);
            best = Math.max(best, dp[j]);
        }
        return best;
    }
}