// Title: Remove Element
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/remove-element/

       {
         if(nums[left]!=val )
         {
          left++;
          k++;
         }
class Solution {
    public int removeElement(int[] nums, int val) 
    {
        
      //Arrays.sort(nums);
      //commenting it out in order to reduce the time complexity

      
       int left=0;
       int right=nums.length-1;
       int k=0;
       while(left<=right)
