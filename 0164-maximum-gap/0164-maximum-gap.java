class Solution {
    public int maximumGap(int[] nums) {
        int gap=0,len = nums.length;
        Arrays.sort(nums);
        if(len<2)
         return 0;
        for(int i=0;i<len-1;i++)  {
            int diff = nums[i+1]-nums[i];
            if(diff>gap)
              gap = diff;
        }
        return gap;
    }
}