class Solution {
    
    public boolean isPalindrome(String s) {

        
        // StringBuilder str = new StringBuilder() ;

        // for( int i = 0 ; i < s.length() ; i++ ){
        //     char ch = Character.toLowerCase(s.charAt(i)) ;
        //     if(Character.isLetterOrDigit(ch))
        //         str.append(ch) ;
        // }

        s = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase() ;
        int l = 0 ; 
        int r = s.length() - 1 ;

        while( l < r ){
            if(s.charAt(l) != s.charAt(r))
                return false ;
            l++ ;
            r-- ;
        }
        return true ;
    }
}