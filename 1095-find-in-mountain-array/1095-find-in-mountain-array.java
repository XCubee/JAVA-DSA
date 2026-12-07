import java.util.HashMap;
import java.util.Map;

class Solution {
    private Map<Integer, Integer> cache;

    // Returns the value at index, calling the API only on a cache miss
    private int getVal(MountainArray mountainArr, int index) {
        return cache.computeIfAbsent(index, k -> mountainArr.get(k));
    }

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        cache = new HashMap<>();

        // Phase 1: find the peak
        int left = 0, right = n - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (getVal(mountainArr, mid) < getVal(mountainArr, mid + 1)) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int peak = left;

        // Phase 2: standard binary search on the ascending half [0, peak]
        left = 0;
        right = peak;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = getVal(mountainArr, mid);
            if (val < target) left = mid + 1;
            else if (val > target) right = mid - 1;
            else return mid;
        }

        // Phase 3: reversed binary search on the descending half [peak, n-1]
        left = peak;
        right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = getVal(mountainArr, mid);
            if (val > target) left = mid + 1;
            else if (val < target) right = mid - 1;
            else return mid;
        }

        return -1;
    }
}