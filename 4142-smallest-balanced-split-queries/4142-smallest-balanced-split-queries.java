import java.util.Arrays;

class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();
        int[] first = new int[26], last = new int[26];
        Arrays.fill(first, Integer.MAX_VALUE);
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            if (first[ch] == Integer.MAX_VALUE) first[ch] = i;
            last[ch] = i;
        }

        int[] ans = new int[queries.length];
        for (int k = 0; k < queries.length; k++) {
            int c = queries[k].charAt(0) - 'a', d = queries[k].charAt(1) - 'a';
            int lo = 0, hi = n - 2, pos = -1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (diff(mid, c, d, first, last) >= 0) { pos = mid; hi = mid - 1; }
                else lo = mid + 1;
            }
            ans[k] = (pos != -1 && diff(pos, c, d, first, last) == 0) ? pos : -1;
        }
        return ans;
    }

    private int diff(int i, int c, int d, int[] first, int[] last) {
        int left = 0, right = 0;
        for (int ch = c; ch <= d; ch++) {
            if (first[ch] <= i) left++;
            if (last[ch] > i) right++;
        }
        return left - right;
    }
}