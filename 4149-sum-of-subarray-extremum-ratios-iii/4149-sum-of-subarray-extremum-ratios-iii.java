class Solution {
    public long extremumRatioSum(int[] nums) {
        long res=0;
        int c=0;
        for (int i=0;i<nums.length; i++) {
            if (i>0 && nums[i]==nums[i-1]){
                c++;
            } else {
                c=1;
            }
            res+=c;
        }
        return res;
    }
}