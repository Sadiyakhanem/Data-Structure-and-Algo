class Solution {
    public int lengthOfLIS(int[] nums) {
      int  n = nums.length;
      // nums i ,prev
        int[][] dp = new int[n+1][n+1];
        for (int i =0;i<=n;i++)
        {
        dp[0][i]=-1;
        }

    
        for(int i=n-1;i>=0;i--)
        {
            for(int j =0;j<n;j++)
            {
                int prev = j-1;
            int skip = dp[i+1][j];
            int take = 0;
            if( prev==-1|| nums[prev]<nums[i])
            {
                take = 1+ dp[i+1][i+1];
                
            }
            
           dp[i][j]= Math.max(skip,take);

        }
        }
        return dp[0][0];
        
    }
}