class Solution {
    public int climbStairs(int n) {
        HashMap<Integer,Integer> fibb = new HashMap<>();
        fibb.put(1,1);
        fibb.put(2,2);

        for (int i=3;i<=n;i++)
        {
            fibb.put(i,fibb.get(i-1)+fibb.get(i-2));
        }

        return fibb.get(n);
    }
}
