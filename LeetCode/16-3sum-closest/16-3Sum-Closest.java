class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int r=0,l=0,n=nums.length;
        Arrays.sort(nums);
        int maxdiff=Integer.MAX_VALUE,sum1=0;
     for(int i=0;i<n-2;i++)
     {
        l=i+1;
        r=n-1;
        int sum=0;
        int diff=0;
        while(l<r)
        {
         sum=nums[i]+nums[r]+nums[l];
        if(sum==target)
        {
          return sum;
        }
        else if(sum<target)
        { 
         diff=Math.abs(sum-target);   
         l++;
        }
        else
        {
          diff=Math.abs(sum-target);  
          r--;
        }
        if(maxdiff>diff) 
        { 
            maxdiff=diff;
            sum1=sum;
        }
        }
     }
     return sum1;      
}
}