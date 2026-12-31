class Solution {
    public int change(int amount, int[] coins) 
      {
          int n =coins.length;

        int[][] dp = new int[coins.length+1][amount+1];
        for(int i=0;i<dp.length;i++)
        {
            dp[i][0]=1;
        }
        for (int j = 1; j <= amount; j++) {
            dp[0][j] = 0;
        }
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=amount;j++)
            {

               int skip = dp[i-1][j];
                int take=0;
                if(coins[i-1]<=j && dp[i][j - coins[i - 1]] != Integer.MAX_VALUE)
                {
                    take =  dp[i][j - coins[i-1]];;
                   
                }
                dp[i][j]=take+skip;
            }

        }
        return dp[n][amount];
        

        
    }
}