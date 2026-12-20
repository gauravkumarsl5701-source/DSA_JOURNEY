class Solution {
    public long subArrayRanges(int[] nums) {
        int i=0;
        long sum=0;
        while (i<nums.length) {
            int j=i;
            int max=nums[i];
            int min=nums[i];
            while(j<nums.length) {
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                sum+=(long)max-min;
                j++;
            }
            i++;
        }
        return sum;
    }
}