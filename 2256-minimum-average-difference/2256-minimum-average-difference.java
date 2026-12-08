class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long mini = Integer.MAX_VALUE;
        int miniInd = 0;
        long preSum = 0;
        long postSum = 0;
        for (int x : nums) postSum += x;    // Total sum, 64-bit
        for (int i = 0; i < n; i++) {
            preSum += nums[i];              // Sum of nums[0..i]
            postSum -= nums[i];             // Sum of nums[i+1..n-1]
            long rightAvg = (i == n - 1) ? 0 : postSum / (n - 1 - i);   // Empty right part counts as 0
            long avgDiff = Math.abs(preSum / (i + 1) - rightAvg);
            if (avgDiff < mini) {           // Strict '<' keeps the smallest index on ties
                mini = avgDiff;
                miniInd = i;
            }
        }
        return miniInd;
    }
}