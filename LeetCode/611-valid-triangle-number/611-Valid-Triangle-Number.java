class Solution {
    public int triangleNumber(int[] nums) 
    {
       Arrays.sort(nums); 
       int res=0;
       for(int i=nums.length-1;i>1;i--)
       {
         int left=0;
         int right=i-1;
         while(left<right)
         {
            int sum=nums[right]+nums[left];
            if(sum>nums[i])
            {
                res=res+(right-left);
                right--;
            }
            else
            {
                left++;
            }
         }
       }    
       return res;
    }
}