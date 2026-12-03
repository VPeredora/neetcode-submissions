class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long result = 0;

        for (int pass = 0; pass < 2; pass++) {
            long limit = pass == 0 ? upper : (long) lower - 1;
            long total = 0;
            int left = 0, right = nums.length - 1;

            while (left < right) {
                if ((long) nums[left] + nums[right] <= limit) {
                    total += right - left;
                    left++;
                } else right--;
            }

            result += pass == 0 ? total : -total;
        }

        return result;
    }
}
