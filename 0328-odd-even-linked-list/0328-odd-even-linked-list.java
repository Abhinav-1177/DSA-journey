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
    public ListNode oddEvenList(ListNode head) {
        ListNode temp=head;
        ListNode t1=new ListNode(-1);
        ListNode odd=t1;
        ListNode t2=new ListNode(-1);
        ListNode even=t2;
        int i=1;
        while(temp!=null){
            if(i%2==0){
                even.next=temp;
                even=even.next;
            }
            else{
                odd.next=temp;
                odd=odd.next;
            }
            i++;
            temp=temp.next;
        }
        even.next=null;
        odd.next=t2.next;
        return t1.next;
    }
}