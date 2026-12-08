class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;

        for(int wt : weights){
            left = Math.max(left,wt);
            right +=wt;
        }
        while(left<right){
            int mid = left+(right-left)/2;

            long currentdays=1;
            long currentload=0;

            for(int wt:weights){
                if(currentload+wt>mid){
                    currentdays++;
                    currentload=0;
                }
                currentload+=wt;
            }
            if(currentdays<=days){
                right = mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}