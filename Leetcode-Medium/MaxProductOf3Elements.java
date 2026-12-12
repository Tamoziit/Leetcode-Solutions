/**
 * Maths + Greedy
 * Time: O(N)
 * Space: O(1)
 */
public class MaxProductOf3Elements {
    public long maxProduct(int[] nums) {
        long prod;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int num : nums) {
            int absNum = Math.abs(num);
            if (absNum > max1) {
                max2 = max1;
                max1 = absNum;
            } else if (absNum > max2) {
                max2 = absNum;
            }
        }

        prod = (long) max1 * max2 * 1_00_000;
        return prod;
    }
}
