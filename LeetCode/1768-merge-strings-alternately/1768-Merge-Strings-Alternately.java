class Solution {
    public String mergeAlternately(String word1, String word2) 
    {
      int len1=word1.length();
      int len2=word2.length();  
      int w1=0;
      int w2=0;
      StringBuilder res=new StringBuilder(word1.length()+word2.length());  
      while(w1!=word1.length() || w2!=word2.length())
      {
         if(w1<len1)
         {
         
         res=res.append(word1.charAt(w1));
         w1++;
         }
         if(w2<len2){
        
         res=res.append(word2.charAt(w2));
         w2++;
         }
         
      } 
      return res.toString();
    }
}