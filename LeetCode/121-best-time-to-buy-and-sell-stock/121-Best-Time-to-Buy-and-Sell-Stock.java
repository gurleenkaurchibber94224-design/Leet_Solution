class Solution {
    public int maxProfit(int[] prices) 
    {
       //if(prices.length==1) return 0; 
      
       int buy=prices[0];
       Integer max_profit=0;

       for(int i=0;i<prices.length;i++)
       {
           if(prices[i]<buy)
            buy=prices[i];       
          max_profit=Math.max(max_profit,prices[i]-buy);
          
       }   
       return max_profit;
    }
}