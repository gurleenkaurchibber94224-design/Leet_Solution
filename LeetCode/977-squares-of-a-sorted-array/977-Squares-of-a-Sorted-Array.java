class Solution {
    public int[] sortedSquares(int[] nums) 
    {
       int left=0;
       int right=nums.length-1;
       int[] res=new int[nums.length];
       int ptr=nums.length-1;

       while(left<=right)
       {
         int sqleft=nums[left]*nums[left];
         int sqright=nums[right]*nums[right];
         if(sqleft<sqright)
         {
            res[ptr--]=sqright;
            right--;
         }
         else
         {
            res[ptr--]=sqleft;
            left++;
         }
       } 
       return res;
    }
}