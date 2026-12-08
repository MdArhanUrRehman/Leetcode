class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        Long prefix[] = new Long[n];
        HashMap<Long, Integer> map = new HashMap<>();

        prefix[0] = (long)nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        Long min = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            int leftSize = i + 1;
            int rightSize = n - i - 1;

            Long left = prefix[i] / leftSize;
            Long right = (prefix[n - 1] - prefix[i]) / (rightSize == 0 ? 1 : rightSize);

            Long diff = Math.abs(left - right);

            if (map.containsKey(diff)) {
                if (i < map.get(diff)) {
                    map.put(diff, i);
                }
            } else {
                map.put(diff, i);
            }

            if(diff < min){
                min = Math.min(min, diff);
            }
        }

        return map.get(min);
    }
}