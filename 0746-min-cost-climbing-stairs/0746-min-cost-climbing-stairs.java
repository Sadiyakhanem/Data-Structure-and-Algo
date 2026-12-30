class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n =cost.length;
        int[] dp = new int[n+2];
        dp[n+1]=0;
        dp[n]=0;
        for(int i =n-1;i>=0;i--)
        {
            int c1 = cost[i]+dp[i+1];
            int c2 = cost[i]+dp[i+2];
           dp[i]= Math.min(c1,c2);
        }
return Math.min(dp[0],dp[1]);
        


         

        
    }
    int mincost(int[] cost,int[] dp, int i)
    {
        if(i>=cost.length)
        {
            return 0;
        }
        if(dp[i]!=-1)
        {
            return dp[i];
        }
        
        
        int c1=cost[i]+mincost(cost,dp,i+1);
      
        int c2 = cost[i]+mincost(cost,dp,i+2);
        
      return dp[i]=Math.min( c1,c2);



    }
}