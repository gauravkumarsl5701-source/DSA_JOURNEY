class Solution {
    public int minimumBuckets(String hams) {
        int n=hams.length();
        int c=0;
        boolean[] bucket=new boolean[n];
       
        for(int i=0;i<n;i++){
            if(hams.charAt(i)=='.'){
                continue;
            }
            else if((i>0 && bucket[i-1])||(i<n-1 && bucket[i+1])){
                continue;
            }
            else if(i+1<n && hams.charAt(i+1)=='.' && !bucket[i+1]){
                bucket[i+1]=true;
                c++;
            }
            else if(i-1>=0 && hams.charAt(i-1)=='.' && !bucket[i-1]){
                bucket[i-1]=true;
                c++;
            }
            else{
                return -1;
            }
        }
        return c;
    }
}