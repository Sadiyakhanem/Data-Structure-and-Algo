class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0;
        

        for(int i=0;i<k;i++)
        {
            sum+=cardPoints[i];
        }
        if(k==cardPoints.length)
        {
            return sum;
        }
        
        int high = cardPoints.length-1;
        int low =k-1;
        int ans =sum;
    
        while(k>0)
        {
            sum=sum-cardPoints[low];
            low--;
            sum=sum+cardPoints[high];
            high--;
            ans =Math.max(ans,sum);
            k--;

        }
        return ans;
    }

}