class Solution {
    public String replaceDigits(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!Character.isDigit(ch)){
                st.add(ch);
            }
            else{
                int num=st.peek()-'0';
                st.push((char)(ch+num));
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.empty()){
            sb.append(st.peek());
            st.pop();
        }
        return sb.reverse().toString();
    }
}