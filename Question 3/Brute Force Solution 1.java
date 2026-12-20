class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> majorityElementArray = new ArrayList<Integer>();
        for(int i=0; i<nums.length; i++) {
            if(majorityElementArray.size()==0 || majorityElementArray.get(0)!=nums[i]) {
                int count = 0;
                for(int j=i; j<nums.length; j++) {
                    if(nums[j] == nums[i])
                        count ++;
                }
                if(count>nums.length/3)
                    majorityElementArray.add(nums[i]);
            }
            if(majorityElementArray.size()==2)
                break;
        }
        return majorityElementArray;
    }
}