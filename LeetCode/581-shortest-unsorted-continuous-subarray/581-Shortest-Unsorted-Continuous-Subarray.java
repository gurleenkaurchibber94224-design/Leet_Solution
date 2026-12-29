class Solution {
    public int findUnsortedSubarray(int[] nums) 
    {
        int left=nums.length-1;
        int right=0;

        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]>nums[i+1])
            {
                max=Math.max(max,nums[i]);
                min=Math.min(min,nums[i+1]);

                left=Math.min(left,i);
                right=Math.max(right,i+1);
            }

        }   
        if(right==0) return 0;

        // expanding the boundries
        while(left>0 && min<nums[left-1])
          left--; 
        while(right<nums.length-1 && max>nums[right+1])
          right++;
         
        return right-left+1; 
    }
}