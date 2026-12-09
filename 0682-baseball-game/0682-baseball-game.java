class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<operations.length;i++){
           String s=operations[i];
            if(!st.empty() && s.equals("C")){
            st.pop();
           }
           else if(!st.empty() && s.equals("D")){
            int val=st.peek()*2;
            st.push(val);
           }
           else if(!st.empty() && st.size()>=2 && s.equals("+")){
            int digit=st.pop();
            int val=st.peek();
            st.push(digit);
            st.push(digit+val);
           }
           else{
            int num=Integer.parseInt(s);
            st.push(num);
           }
        }
        int sum=0;
        while(!st.empty()){
            sum=sum+st.peek();
            st.pop();
        }
        return sum;
    }
}