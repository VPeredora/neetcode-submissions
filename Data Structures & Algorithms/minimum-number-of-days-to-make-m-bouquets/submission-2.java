class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) return -1;

        int l = Integer.MAX_VALUE, r = 0;
        for (int day : bloomDay) {
            l = Math.min(l, day);
            r = Math.max(r, day);
        }

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (isEnough(bloomDay, mid, m, k)) r = mid;
            else l = mid + 1;
        }

        return l;
    }

    private boolean isEnough(int[] bloomDay, int day, int m, int k) {
        int bouquets = 0, flowers = 0;

        for (int bloom : bloomDay) {
            if (bloom <= day) {
                if (++flowers == k) {
                    bouquets++; flowers = 0;
                } 
            } else flowers = 0;
        }

        return bouquets >= m;
    }
}
