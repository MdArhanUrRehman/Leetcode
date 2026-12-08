class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        Long prefix = 0L;

        prefix = (long)nums[0];

        for (int i = 1; i < n; i++) {
            prefix+= nums[i];
        }

        Long min = Long.MAX_VALUE;
        int idx = -1;
        Long sum = 0L;

        for (int i = 0; i < n; i++) {
            sum+=nums[i];
            int leftSize = i + 1;
            int rightSize = n - i - 1;

            Long left = sum / leftSize;
            Long right = (prefix - sum) / (rightSize == 0 ? 1 : rightSize);

            Long diff = Math.abs(left - right);

            if(diff < min){
                min = Math.min(min, diff);
                idx = i;
            }
        }

        return idx;
    }
}