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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null) return null;

        // find the length
        int length = 0;
        ListNode temp = head;
        while(temp!=null){
            length++;
            temp = temp.next;
        }

        //calulate the position
        int pos = length - n;

        //if the position is 0 then delete the first node
        if(pos == 0) return head.next;


        //remove the element at the place of the position
        ListNode curr = head;
        for(int i=0;i<pos-1;i++){
            curr = curr.next;
        }

        if(curr.next == null){
            curr = null;
        }else curr.next = curr.next.next;

        return head;
        
    }
}