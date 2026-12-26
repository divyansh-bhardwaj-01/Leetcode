class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer>st=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
                if(!st.isEmpty() && st.contains(bulbs.get(i))){
                    st.remove(bulbs.get(i));
                }
                else{
                    st.add(bulbs.get(i));
                }
             
        }
       List<Integer>ans=new ArrayList<>();
       for(int i:st){
        ans.add(i);
       }
       Collections.sort(ans);
       return ans;
    }
}