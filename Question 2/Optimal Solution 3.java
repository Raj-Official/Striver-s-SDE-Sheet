class Solution {
    public int maxSubArray(int[] nums) {
        int maximum = Integer.MIN_VALUE;
        int sum = 0;
        for(int num:nums) {
            sum += num;
            if(sum>maximum)
                maximum = sum;
            if(sum<0)
                sum = 0;
        }
        return maximum;
    }
}