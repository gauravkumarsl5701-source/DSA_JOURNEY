class Solution {
    public String[] assignUmbrella(int[] rain) {
        int c1=0;
        int c2=0;
        int n=rain.length;
        String a="Alice";
        String b="Bob";
        String c="None";
        String[] ans=new String[rain.length];
        for(int i=0;i<n-1;i++){
            if(rain[i]==1 && rain[i+1]==1){
                if(c1<=c2){
                    c1++;
                    ans[i]=a;
                }
                else{
                    c2++;
                    ans[i]=b;
                }
               
            }
            else if(rain[i]==1 && rain[i+1]!=1){
                c2++;
                ans[i]=b;
            }
            else{
                ans[i]=c;
            }
        }
        if(rain[n-1]==1){
            ans[n-1]=b;
        }
        else{
            ans[n-1]=c;
        }
        return ans;
    }
}