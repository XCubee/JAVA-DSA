class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int guess = left + (right - left) / 2;

            
            if (nums[guess] > nums[n - 1]) {
                left = guess + 1;
            }
            
            else {
                right = guess;
            }
        }

        return nums[left];
    }
}