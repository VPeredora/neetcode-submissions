class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0, r = 0;
        int result = r;

        for (int num : nums) {
            l = Math.max(l, num);
            r += num;
        }

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (canSplit(nums, mid, k)) {
                result = mid;
                r = mid - 1;
            } else l = mid + 1;
        }

        return result;
    }

    private boolean canSplit(int[] nums, int max, int k) {
        int subarrays = 0, curSum = 0;

        for (int num : nums) {
            curSum += num;

            if (curSum > max) {
                curSum = num;
                subarrays++;
            }
        }
        
        return ++subarrays <= k;
    }
}