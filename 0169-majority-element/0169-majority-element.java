class Solution {
    public int majorityElement(int[] nums) {
        int i;
        int n=nums.length;
        int cnt=0;
        int elm=nums[0];
        for(i=0;i<n;i++){
            if(cnt==0){
                cnt++;
                elm=nums[i];
            }
            else if(elm==nums[i]){
                cnt++;

            }
            else if(elm!=nums[i]){
                cnt--;
            }
        }
        
        
        return elm;
    }
}