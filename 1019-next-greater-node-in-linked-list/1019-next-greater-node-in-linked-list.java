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
    public int[] nextLargerNodes(ListNode head) {
        int count=0;
        ListNode len=head;
        ListNode temp=head;
        while(len!=null){
            count++;
            len=len.next;
        }
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i=0;i<count;i++){
            int c=0;
            ListNode value=temp;
            ListNode newn=temp.next;
            while(newn!=null){
                if(value.val<newn.val){
                    c++;
                    ans.add(newn.val);
                    break;
                }
                newn=newn.next;
            }
           if(c==0){
            ans.add(0);
           }
           temp=temp.next;
        }
        int[] arr=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
          arr[i]=ans.get(i);
        }
        return arr;
    }
}