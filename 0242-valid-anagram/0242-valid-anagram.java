class Solution {
    public boolean isAnagram(String s1, String s2) {
        if(s1.length()!=s2.length()){
            return false;
        }
        int i;
        int arr1[]=new int[26];
        int arr2[]=new int[26];
        for(i=0;i<s1.length();i++){
            arr1[s1.charAt(i)-'a']++;
        }
        for(i=0;i<s2.length();i++){
            arr2[s2.charAt(i)-'a']++;
        }
        for(i=0;i<26;i++){
            if(arr1[i]!=arr2[i]){
                return false;
            }
        }
        return true;
    }
}