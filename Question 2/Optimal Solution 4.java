class Solution {
    public void maxSubArray(int[] nums) {
        int n=nums.length;
        int maximum = Integer.MIN_VALUE;
        int sum = 0;
        int start = -1;
        int arrStart = -1, arrEnd = -1;
        for(int i = 0; i<n; i++) {
            if(sum==0)
                start = i;
            sum += nums[i];
            if(sum>maximum) {
                maximum = sum;
                arrStart = start;
                arrEnd = i;
            }
            if(sum<0)
                sum = 0;
        }
        for(int i=arrStart; i<=arrEnd; i++) {
            System.out.println(nums[i]);
        }
    }
}