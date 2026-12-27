class Solution {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> threeSum(int[] nums) 
    {
        List<Integer> triplet;
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n-2;i++)
        {
            if(i!=0 && nums[i]==nums[i-1]) continue;
            int num=nums[i];
            int left=i+1;
            int right=n-1;
            
           
            while(left<right)
            {
                 triplet=new ArrayList<>();
                int sum=nums[left]+nums[right];
                if(sum==-num)
                {
                  triplet.add(num);
                  triplet.add(nums[left]);
                  triplet.add(nums[right]);
                  res.add(triplet);
                  left++;
                  right--;
                 while(left<n-1 && nums[left]==nums[left-1]) left++;
                 while(right>=0 && nums[right]==nums[right+1]) right--;
                }  
                else if(sum>-num)
                 right--;
                else 
                 left++;   
            }
           
        }
        return res;
    }
}