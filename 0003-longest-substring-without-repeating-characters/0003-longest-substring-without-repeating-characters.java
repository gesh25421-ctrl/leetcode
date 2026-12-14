class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> n=new HashSet<Character>();
        char ch;
        int max=0,left=0;
        for(int i=0;i<s.length();i++){
            ch=s.charAt(i);
            while(n.contains(ch)){
                n.remove(s.charAt(left));
                left++;
            }
            n.add(ch);
            max=Math.max(max,n.size());

        }
        return max;
    }
}