class Solution {
    public int[] getConcatenation(int[] nums) 
    {
       int ans[]=new int[2*nums.length];
       int left=0;
       int right=nums.length;

       while(right<ans.length)
       {
         ans[right]=ans[left]=nums[left];
         left++;
         right++;
       }  
       return ans;
    }
}