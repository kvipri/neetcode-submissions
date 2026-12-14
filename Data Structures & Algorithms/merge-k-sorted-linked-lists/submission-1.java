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

        ListNode result = null ;
        //merge all
        for(int i = 0 ; i < lists.length ; i ++ ){

           result =  sortmergeTwoLists(result, lists[i]);

        }


        //sort
        return result;
    }

    private ListNode sortmergeTwoLists(ListNode list1, ListNode list2){
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode dummy = new ListNode(0); 
        ListNode head = dummy;

        while(temp1!= null && temp2!= null){
            
            if(temp1.val <= temp2.val){
                head.next = temp1;
                temp1= temp1.next;
            }else {
                head.next =  temp2;
                temp2 = temp2.next;
            }

            head = head.next;
        }

            if(temp1!= null){
                head.next = temp1;
            }else{
                head.next = temp2;
            }

        return dummy.next;  
    }
}
