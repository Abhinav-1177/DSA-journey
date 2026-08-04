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
    public void reorderList(ListNode head) {
        List<ListNode> l=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            l.add(temp);
            temp=temp.next;
        }
        ListNode res=new ListNode(0);
        temp=res;
        int left=0;
        int right=l.size()-1;
        while(left<right){
            res.next=l.get(left);
            left++;
            res=res.next;
            res.next=l.get(right);
            right--;
            res=res.next;

        }
        if(left==right){
            res.next=l.get(left);
            res=res.next;
        }
         res.next=null;
        // head=temp.next;

    }
}