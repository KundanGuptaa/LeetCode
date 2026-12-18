class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] prefNums=new long[n+1];
        long[] prefCost=new long[n+1];

        for(int i=0;i<n;i++){
            prefNums[i+1]=prefNums[i]+nums[i];
            prefCost[i+1]=prefCost[i]+cost[i];
        }

        long[] dp=new long[n+1];
        dp[n]=0;
        long totalCost=prefCost[n];

        for(int l=n-1;l>=0;l--){
            long minVal=Long.MAX_VALUE;
            long costBeforeL=prefCost[l];
            long suffixPenalty=(long) k* (totalCost-costBeforeL);

            for(int j=l+1;j<=n;j++){
                long subCost=prefNums[j]*(prefCost[j]-costBeforeL)+dp[j];
                if(subCost<minVal){
                    minVal=subCost;
                }
            }
            dp[l]=minVal+suffixPenalty;
        }
        return dp[0];
    }
}