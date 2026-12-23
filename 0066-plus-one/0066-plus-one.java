class Solution {
    public int[] plusOne(int[] nums) {
        int n=nums.length;
        for(int j=n-1;j>=0;j--){
            if(nums[j]<9){
                nums[j]++;
                return nums;
            }
            else if(nums[j]==9){
                nums[j]=0;
            }
        }
        int[] arr=new int[n+1];
        arr[0]=1;
        return arr;
    }
}