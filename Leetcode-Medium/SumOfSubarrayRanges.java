public class SumOfSubarrayRanges {
    /**
     * Brute force - Enumeration
     * Time: O(N^3)
     * Space: O(1)
     */
    public long subArrayRanges_1(int[] nums) {
        long rangeSum = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;

                for (int k = i; k <= j; k++) {
                    min = Math.min(min, nums[k]);
                    max = Math.max(max, nums[k]);
                }

                rangeSum += (long) max - min;
            }
        }

        return rangeSum;
    }

    /**
     * Optimized - Enumeration
     * Time: O(N^2)
     * Space: O(1)
     */
    public long subArrayRanges_2(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; ++left) {
            int minVal = nums[left], maxVal = nums[left];

            for (int right = left; right < n; ++right) {
                minVal = Math.min(minVal, nums[right]);
                maxVal = Math.max(maxVal, nums[right]);

                answer += maxVal - minVal;
            }
        }

        return answer;
    }
}
