class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int max=-1;
        int[] temp=new int[n];
        temp[n-1]=max;
        max=arr[n-1];
        for(int i=n-2;i>=0;i--){    
            temp[i]=max;
            if(arr[i]>max){
                max=arr[i];         
            }
        }
        return temp;
    }
}