// Title: Delete the Middle Node of a Linked List
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/

    public ListNode deleteMiddle(ListNode head) {
        ListNode prev=null;
        ListNode slow=head;
        ListNode fast=head;

        if(head.next==null) return null;
        while(fast!=null && fast.next!=null)
