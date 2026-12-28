class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character,Integer>mp=new HashMap<>();
        long ans =0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int j=mp.getOrDefault(ch, 0);

            while(t.charAt(j)!=ch){
                j++;
            }
            ans=ans+Math.abs(i-j);
            mp.put(ch,j+1);
        }
        return ans;
    }
}