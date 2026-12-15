// Title: Letter Combinations of a Phone Number
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/letter-combinations-of-a-phone-number/

        return;
       }
       str=str.append(ch.charAt(j));
class Solution {
    List<String> res=new ArrayList<>();
    public void result(String[] map,String digits,StringBuilder str,
    int i,int n,int j)
    {
      if(i==n)
      {
        res.add(str.toString());
        return;
      }

      String ch=map[digits.charAt(i)-'0'];

       if(j==ch.length())
       {
