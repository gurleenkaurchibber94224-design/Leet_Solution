class Solution {
    public int minSubArrayLen(int target, int[] nums) {
int low=0,high=0,ans=0,len=0,res=Integer.MAX_VALUE;
        while(high!=nums.length)
        {
           ans=ans+nums[high]; 
           while(ans>=target)
           {
             len=high-low+1;
             res=Math.min(res,len);
             ans=ans-nums[low];
             low++;
           }
           high++;
        }
        if(low==0)return 0;
        return res;
    }
}