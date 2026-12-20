class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
            return false;
        int arr[]=new int[26];
        for(int i=0;i<26;i++){
            arr[i]=0;
        }
        for(int i=0;i<s.length();i++){
            arr[25-('z'-s.charAt(i))]++;
        }
        for(int i=0;i<t.length();i++){
            arr[25-('z'-t.charAt(i))]--;
        }
        for(int i=0;i<26;i++){
            if(arr[i]!=0)
            return false;
        }
        return true;
    }
}