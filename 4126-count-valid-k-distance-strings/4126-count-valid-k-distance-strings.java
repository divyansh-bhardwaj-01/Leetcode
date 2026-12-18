class Solution {
    public int countValidStrings(int n, int k) {
        long ans=1;
        int num=26;
        for(int i=1;i<=k;i++){
           ans=(ans*num)%1000000007;
        }
        num=25;
        for(int i=k;i<n;i++){
            ans=(ans*num)%1000000007;
        }
        return (int)ans;
    }
}