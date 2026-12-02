class Solution {
    public int maxProfit(int[] prices) {
         int n =prices.length;
         //trans = 1 buy , 1sell
        int k =4;

    
        int[][] dp = new int[n+1][k+1];
        for(int i=0;i<=k;i++)
        {
            dp[n][i]=0;
        }
        for(int j=0;j<=n;j++)
        {
            dp[j][0]=0;
        }

    
        for(int i = n-1;i>=0;i--)//n
        {
            for(int j=1;j<=k;j++)//k
            {
              if(j %2 == 0) { // Buy
                    int c1 = dp[i+1][j-1] - prices[i];
                    int c2 = dp[i+1][j];

                    dp[i][j] = Math.max(c1,c2);
                }
                else { // Sell
                    int c1 = dp[i+1][j-1] + prices[i];
                    int c2 = dp[i+1][j];

                    dp[i][j] = Math.max(c1,c2);
                }

            }
        }
        return dp[0][k];
        
        
    }
}