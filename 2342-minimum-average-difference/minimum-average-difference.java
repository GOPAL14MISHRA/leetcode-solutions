class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }
        long prefixSum=0;
        long result = Long.MAX_VALUE;
        int index = 0;
        for (int i = 0; i < n; i++) {
            prefixSum+=nums[i];
            long leftAvg = prefixSum / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum-prefixSum) / (n - i - 1);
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