// Title: Move Zeroes
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/move-zeroes/

       while(idx<nums.length)

       {
         if(fast<nums.length && nums[fast]==0) count++;
         else if(fast<nums.length && nums[fast]!=0)
         {
            nums[idx]=nums[fast];
            idx++;
         }
         else
         {
            nums[idx]=0;
            idx++;
         }
         fast++;
       }  
    }
}
