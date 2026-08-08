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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0){
            return null;
        }
        ListNode ptr=lists[0];
        for(int i=1;i<lists.length;i++){
            ListNode l2=lists[i];
            // if(ptr.val>l2.val){
            //     ptr=l2;
            //     l2=l2.next;
            // }
            ListNode l1=ptr;
            ListNode res=new ListNode(0);
            ListNode temp=res;

            while(l1!=null || l2!=null){
                if(l1!=null && l2!=null){
                    if(l1.val<=l2.val){
                        temp.next=l1;
                        l1=l1.next;
                        temp=temp.next;
                    }
                    else{
                        temp.next=l2;
                        l2=l2.next;
                        temp=temp.next;
                    }
                }
                else if(l1!=null){
                    temp.next=l1;
                    l1=l1.next;
                    temp=temp.next;
                }
                else{
                    temp.next=l2;
                    l2=l2.next;
                    temp=temp.next;
                }
            }
            ptr=res.next;
        }
        return ptr;
    }
}