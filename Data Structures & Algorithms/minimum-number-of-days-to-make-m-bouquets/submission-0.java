class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if (m * k > bloomDay.length) return -1;

        int l = 0, r = 0, result = -1;
        for (int day : bloomDay)
            r = Math.max(r, day);
        
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int bouquets = 0, flowers = 0;

            for (int day : bloomDay) {
                if (day <= mid) {
                    if (++flowers == k) {bouquets++; flowers = 0;}
                } else flowers = 0;
                if (bouquets >= m) break;
            }

            if (bouquets >= m) {
                result = mid;
                r = mid - 1;
            } else l = mid + 1;
        }

        return result;
    }
}
