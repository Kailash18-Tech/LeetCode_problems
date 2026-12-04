class Solution {
    public int change(int amount, int[] coins) {
        
        int[][] dp = new int[coins.length][amount+1] ;

        for( int i = 0 ; i < dp.length ; i++ )
            dp[i][0] = 1 ;
        for( int i = 0 ; i < dp[0].length ; i++ )
            if( i%coins[0] == 0 )
                dp[0][i] = 1 ;
        for( int i = 1 ; i < dp.length ; i++ ){
            for( int j =1 ; j < dp[0].length ; j++ ){
                if( j < coins[i] )
                    dp[i][j] = dp[i-1][j] ;
                else{
                    int sum = dp[i-1][j] + dp[i][j-coins[i]];
                    dp[i][j] = sum ;
                }
            }
        }
        return dp[dp.length-1][dp[0].length-1] ;
    }
}