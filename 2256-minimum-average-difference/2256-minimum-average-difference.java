class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        long left=0;
        long min=Integer.MAX_VALUE;
        int ans=0;
        for(int num:nums){
            total+=num;
        }
        for(int i=0;i<n;i++){
            left+=nums[i];
            long leftavg=left/(i+1);
            long rightavg=0;
            if(i!=n-1){
                rightavg=(total-left)/(n-i-1);
            }     
            long avgdiff=Math.abs(leftavg-rightavg);
            if(avgdiff<min){
                min=avgdiff;
                ans=i;
            }
        }
        return ans;
    }
}