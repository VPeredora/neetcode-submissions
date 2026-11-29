class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long result = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            int lowest = lower - nums[i];
            int highest = upper - nums[i];
            
            int idxLower = binarySearch(nums, i + 1, lowest);
            int idxUpper = binarySearch(nums, i + 1, highest + 1);
            
            result += idxUpper - idxLower;
        }

        return result;
    }

    private int binarySearch(int[] nums, int start, int target) {
        int l = start, r = nums.length;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] >= target) r = mid;
            else l = mid + 1;
        }

        return l;
    }
}
