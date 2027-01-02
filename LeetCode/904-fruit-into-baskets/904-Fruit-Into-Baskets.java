class Solution {
    public int totalFruit(int[] fruits) {
        int low=0,ans=0,res=1;
        Map<Integer,Integer> freq=new HashMap<>();
        for(int high=0;high<fruits.length;high++)
        {
           int c=fruits[high];
           freq.put(c,freq.getOrDefault(c,0)+1);
           while(freq.size()>2)
           {
            int lecr=fruits[low];
            freq.put(lecr,freq.get(lecr)-1);             
            if(freq.get(lecr)==0)
            freq.remove(lecr);
            low++; 
           }
           if(freq.size()<=2)
           {
             res=Math.max(res,high-low+1);
           }
        }
        return res;
    }
}