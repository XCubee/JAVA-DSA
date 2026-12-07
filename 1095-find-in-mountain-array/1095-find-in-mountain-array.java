class Solution{
public int findInMountainArray(int target, MountainArray mountainArr) {
    int n = mountainArr.length();

    // Phase 1: Find peak
    int left = 0, right = n - 1;
    while (left < right) {
        int mid = left + (right - left) / 2;
        if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
            left = mid + 1;
        } else {
            right = mid;
        }
    }
    int peak = left;

    // Phase 2: Search ascending [0, peak]
    left = 0; right = peak;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        int val = mountainArr.get(mid);
        if (val == target) {
            return mid;
        } else if (val < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }

    // Phase 3: Search descending [peak, n-1]
    left = peak; right = n - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        int val = mountainArr.get(mid);
        if (val == target) {
            return mid;
        } else if (val > target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }

    return -1;
}
}