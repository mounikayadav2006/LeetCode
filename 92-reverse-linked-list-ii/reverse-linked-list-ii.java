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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode tempR=head;
        ListNode tempL=head;
        ListNode before=null;
        for(int i=1;i<right;i++){

            tempR=tempR.next;
        }
        ListNode prev=tempR.next;
        for(int i=1;i<left;i++){
            before = tempL;
            tempL=tempL.next; 
        }
        ListNode temp=tempL;
         ListNode after = tempR.next;
        while(temp!=after){
            ListNode front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        if(before!=null){
            before.next=prev;
        }
        else{
            head=prev;
        }
        return head;
        
    }
}