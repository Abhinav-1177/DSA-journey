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
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode curr=head;
        ListNode prev=null;
        int pos=1;
        ListNode leftNode=null;
        ListNode ptr1=dummy;
        while(pos<right+1){
            if(pos>left){
                ListNode nextTemp=curr.next;
                curr.next=prev;
                prev=curr;
                curr=nextTemp;
            }
            else if(pos==left){
                leftNode=curr;
                prev=curr;
                curr=curr.next;
            }
            else{
                ptr1=curr;
                prev=curr;
                curr=curr.next;
            }
            pos+=1;
        }
        ptr1.next=prev;
        leftNode.next=curr;

        
        return dummy.next;
    }
}