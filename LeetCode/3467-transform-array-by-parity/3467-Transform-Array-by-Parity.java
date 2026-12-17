class Solution {
    public int[] transformArray(int[] nums) 
    {
      if(nums.length==1)
      {if(nums[0]%2==0) return new int[]{0};
        else return new int[]{1};
      } 
        
      int right=nums.length-1;
      int left=0;
      while(left <= right)
      {
         if(nums[left]%2==0 && nums[right]%2!=0) 
         {
            nums[left]=0;
            nums[right]=1;
            left++;
            right--;
         }
         else if(nums[left]%2==0)
         {
            nums[left]=0;
            left++;
         }
         else if(nums[right]%2!=0)
         {
            nums[right]=1;
            right--;
         } 
         else
         {
            nums[left]=0;
            nums[right]=1;
            left++;
            right--;
         }  
      }   
      return nums;  
    }
}