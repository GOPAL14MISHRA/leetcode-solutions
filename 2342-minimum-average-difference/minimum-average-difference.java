class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pref = new long[n];
        long[] suff = new long[n];

        long preSum = 0;
        long suffSum = 0;
        for (int i = 0; i < n; i++) {
            preSum += nums[i];
            suffSum += nums[n - i - 1];
            pref[i] = preSum;
            suff[n - i - 1] = suffSum;
        }
        long result = Long.MAX_VALUE;
        int index = 0;
        for (int i = 0; i < n; i++) {
            long leftAvg = pref[i] / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = suff[i + 1] / (n - i - 1);
            }
            long absDiff = Math.abs(leftAvg - rightAvg);
            if (absDiff < result) {
                result = absDiff;
                index = i;
            }
        }

        return index;
    }
}