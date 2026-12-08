class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        long prefixSum = 0;
        int ans = 0;

        for(int x : nums) totalSum+=x;
        long minDiff = Long.MAX_VALUE;
        for(int i = 0 ; i < n ; i++){
           prefixSum +=nums[i];
            long lavg = prefixSum / (i+1);
            long ravg = 0;
            if(i!=n-1){
                ravg = (totalSum - prefixSum) / (n-i-1);
            }
            long diff = Math.abs(lavg - ravg);
            if(diff<minDiff){
                minDiff = diff;
                ans = i;
            }
        } 
        return ans;
    }
}