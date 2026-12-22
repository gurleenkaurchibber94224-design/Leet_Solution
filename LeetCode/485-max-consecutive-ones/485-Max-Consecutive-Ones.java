class Solution {
    public int findMaxConsecutiveOnes(int[] nums) 
    {
      int count=0;
      int maxcount=0;
      for(int i=0;i<=nums.length;i++)
      {
         if(i==nums.length || nums[i]==0) 
        {
         maxcount=Math.max(maxcount,count);
         count=0;
        }
         else count++;
      }  
      return maxcount;  
    }
}