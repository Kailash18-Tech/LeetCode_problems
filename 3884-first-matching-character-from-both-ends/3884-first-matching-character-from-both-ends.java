class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0 ;
        int n =s.length() ;
        while( left <= n-left-1  ){
            if(s.charAt(left) == s.charAt(n-left-1)){
               return left ;
            }
            left++;
        }
        return -1 ;
    }
}