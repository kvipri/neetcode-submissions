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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0,head);
        ListNode previousgroup = dummy;

        

        while(true){
            ListNode kth = previousgroup;
        for(int i =0;i < k && kth!= null ; i++){
            kth = kth.next;
        }

        if( kth == null ){
            break;
        }

        ListNode nextgroup = kth.next;

        ListNode prev = nextgroup;
        ListNode current = previousgroup.next;


        while(current!= nextgroup){
            ListNode next = current.next ;
            current.next = prev ;
            prev = current ;
            current = next ;
        }

        ListNode currentgrouphead = previousgroup.next;
        previousgroup.next = kth;
        previousgroup = currentgrouphead ;
        }

        return dummy.next;


    }
}
