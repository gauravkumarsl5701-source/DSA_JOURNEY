class Solution {
    public int maxProduct(int[] nums) {
        int i;
        int j;
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        for(i=0;i<n;i++){
            int prod=1;
            for(j=i;j<n;j++){
                prod*=nums[j];
                max=Math.max(prod,max);
            }
        }
        return max;
    }
}