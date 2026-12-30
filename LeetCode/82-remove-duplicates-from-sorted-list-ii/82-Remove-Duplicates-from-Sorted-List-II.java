/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
       ListNode res=head;
       ListNode prev=null;
       ListNode slow=head;
       ListNode fast=null;
       if(head!=null) fast=head.next;

       while(fast!=null)
       {
           if(slow.val!=fast.val)
           {
              prev=slow;
              slow=fast;
              fast=fast.next;
           }
           else
           {
             fast=fast.next;
             while(fast!=null && fast.val==slow.val) fast=fast.next;
             if(prev==null) 
             {
                //prev=fast;
                res=fast;;
             }  
             else prev.next=fast;
             slow=fast;
             if(fast!=null)fast=fast.next;
           }
       }
       return res;
    }
}