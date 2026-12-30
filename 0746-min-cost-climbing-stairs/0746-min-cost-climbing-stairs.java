class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length+1];
         Arrays.fill(dp, -1);
        int ans1= mincost(cost,dp,0);
        int ans2=mincost(cost,dp,1);
        return Math.min(ans1,ans2);


        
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