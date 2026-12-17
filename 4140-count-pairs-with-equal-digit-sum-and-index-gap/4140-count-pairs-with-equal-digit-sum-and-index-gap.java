class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] ds = new int [n];
        for (int i = 0 ; i < n ; i++ ) ds[i] = digitSum(nums[i]);

        int []cnt = new int[82];
        long count = 0; 
        for (int j = d; j < n ; j++){
           cnt[ds[j-d]]++;
            count += cnt [ds[j]];
        }
        return count ;
    }
    private int digitSum ( int x){
        int s  =0 ;
        while (x > 0) {s += x % 10; x /=10;}
        return s;
    }
}