class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        Long ans=(long)nums[nums.length-2]*(long)nums[nums.length-1];
            ans=ans*(100000);
        return ans;
    }
}