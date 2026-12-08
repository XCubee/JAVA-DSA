class Solution{
public int maxDistance(int[] position, int m) {
    Arrays.sort(position);
    int n = position.length;
    int low = 1;
    int high = position[n - 1] - position[0];
    int result = 1;

    while (low <= high) {
        int mid = low + (high - low) / 2;
        int count = 1;
        int lastPlaced = position[0];

        for (int i = 1; i < n; i++) {
            if (position[i] - lastPlaced >= mid) {
                count++;
                lastPlaced = position[i];
                if (count == m) break;
            }
        }

        if (count >= m) {
            result = mid;
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }

    return result;
}
}