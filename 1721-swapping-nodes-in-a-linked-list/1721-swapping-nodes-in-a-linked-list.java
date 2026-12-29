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
    public ListNode swapNodes(ListNode head, int k) {
         int count=1;
        ListNode temp=head;
        int node1=0;
        int node2=0;
        while(temp!=null){
            if(count==k){
                node1=temp.val;
            }
            count++;
            temp=temp.next;
        }
        int l=count-k-1;
        temp=head;
        count=0;

        while(temp!=null){
            if(count==l){
                node2=temp.val;
            }
            count++;
            temp=temp.next;
        }
        temp=head;
        count=1;
        while(temp!=null){
           if(count==k){
            temp.val=node2;
           }
           if(count==l+1){
            temp.val=node1;
           }
           temp=temp.next;
           count++;
        }
         return head;
    }
}