class Solution {
    public int waysToMakeFair(int[] nums) {
         if(nums.length==1){
            return 1;
        }
        int[] pref=new int[nums.length];
        int[] suff=new int[nums.length];
        pref[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            if(i%2==0){
                pref[i]=nums[i]+pref[i-2];
            }
            else{
                if(i!=1){
                    pref[i]=nums[i]+pref[i-2];
                }
                else{
                    pref[i]=nums[i];
                }
            }
        }
        suff[nums.length-1]=nums[nums.length-1];
        suff[nums.length-2]=nums[nums.length-2];

        for(int i=nums.length-3;i>=0;i--){
             suff[i]=suff[i+2]+nums[i];
        }
        int count=0;
        int n=nums.length;

        for(int i=0;i<nums.length;i++){
            int leftEven=0;
            int leftOdd=0;
            int rightEven=0;
            int rightOdd=0;

            if(i>0){
                leftEven=pref[i-1];
            }

            if(i>1){
                leftOdd=pref[i-2];
            }

            if(i<nums.length-1){
                rightEven=suff[i+1];
            }

            if(i<nums.length-2){
                rightOdd=suff[i+2];
            }

            int evenSum=leftEven+rightOdd;
            int oddSum=leftOdd+rightEven;

            if(evenSum==oddSum){
                count++;
            }
        }     
        return count;
    }
}