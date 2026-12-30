class Solution {
    private int[] prefSum;
    private int N;

    public int splitArray(int[] nums, int k) {
        N = nums.length;
        prefSum = new int[N + 1];
        for (int i = 0; i < N; i++)
            prefSum[i + 1] = prefSum[i] + nums[i];

        int l = Integer.MIN_VALUE, r = 0;

        for (int num : nums) {
            l = Math.max(l, num);
            r += num;
        }

        int result = r;
        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (canSplit(mid, k)) {
                result = mid;
                r = mid - 1;
            } else l = mid + 1;
        }

        return result;
    }

    private boolean canSplit(int target, int k) {
        int subarrays = 0, i = 0;

        while (i < N) {
            int l = i + 1, r = N;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (prefSum[mid] - prefSum[i] <= target) l = mid + 1;
                else r = mid - 1;
            }

            i = r;
            if (++subarrays > k) return false;
        }

        return true;
    }
}