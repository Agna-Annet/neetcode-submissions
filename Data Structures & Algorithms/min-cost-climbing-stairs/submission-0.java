class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        HashMap<Integer,Integer> dp=new HashMap<>();
        dp.put(0,0);
        dp.put(1,0);
        for(int i=2;i<=n;i++)
        {
            dp.put(i,Math.min(dp.get(i-1)+cost[i-1],dp.get(i-2)+cost[i-2]));
        }

        return dp.get(n);
    }
}
