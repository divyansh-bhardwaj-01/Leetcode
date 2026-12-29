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
        ListNode temp1=new ListNode(0);
        ListNode temp2=new ListNode(0);
        ListNode res1=temp1;
        ListNode res2=temp2;
        int count=0;
        while(temp!=null){
            if(count%2==0){
                temp1.next=temp;
                temp1=temp1.next;
            }
            else{
                temp2.next=temp;
                temp2=temp2.next;
            }
            temp=temp.next;
            count++;
        }
        temp2.next=null;
        temp1.next=res2.next;
        return res1.next;
    }
}