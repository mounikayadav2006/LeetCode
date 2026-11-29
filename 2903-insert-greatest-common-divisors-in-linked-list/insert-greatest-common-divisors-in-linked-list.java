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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp=head;
        ListNode prev;
        while(temp!=null && temp.next!=null){
            prev=temp;
            temp=temp.next;

            int a=prev.val;
            int b=temp.val;
            ListNode newNode=new ListNode(gcd(a,b));
            prev.next = newNode;
            newNode.next = temp;
            //temp=temp.next.next;


        }
        return head;
    }
    static int gcd(int a,int b){
        while(b!=0){
                int temp=b;
                b=a%b;
                a=temp;
            }
            return a;
    }

}