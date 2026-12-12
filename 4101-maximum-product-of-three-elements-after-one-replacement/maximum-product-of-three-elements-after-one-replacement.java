class Solution {
    public long maxProduct(int[] nums) {
        int rep = 1_000_00;
        long max1 = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;
        long max3 = Integer.MIN_VALUE;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            long num =(long) Math.abs(nums[i]);
            if (num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max3 = max2;
                max2 = num;
            } else if (num > max3) {
                max3 = num;
            }
        }

        return ((long)rep * max1 * max2);
    }
}