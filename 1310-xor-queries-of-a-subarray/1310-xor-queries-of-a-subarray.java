class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] ans=new int[queries.length];
        int[] pref=new int[arr.length];
        pref[0]=arr[0];
        for(int i=1;i<arr.length;i++){
           pref[i]=pref[i-1]^arr[i];
        }
        for(int i=0;i<queries.length;i++){
           int num1=queries[i][0];
           int num2=queries[i][1];
           if(num1==0){
            ans[i]=pref[num2];
           }
           else{
            ans[i]=pref[num2]^pref[num1-1];
           }
        }
        return ans;
    }
}