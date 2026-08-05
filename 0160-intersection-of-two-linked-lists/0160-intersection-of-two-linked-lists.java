/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1=headA;
        ListNode temp2=headB;
        Set<ListNode> l=new HashSet<>();
        while(temp1!=null || temp2!=null){
            if(temp1!=null){
                if(l.add(temp1)){
                    temp1=temp1.next;
                }
                else{
                    return temp1;
                }
            }
            if(temp2!=null){
                if(l.add(temp2)){
                    temp2=temp2.next;
                }
                else{
                    return temp2;
                }
            }

        }
        // while(temp2!=null){
        //     if(l.contains(temp2)){
        //         return  temp2;
        //     }
        //     temp2=temp2.next;
        // }
        return null;
    }
}