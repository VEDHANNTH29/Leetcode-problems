class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum=0;
        for(int number:nums) totalSum+=number;
        if(totalSum%2!=0) return false;
        int targetSum=totalSum/2;
        boolean[] dp=new boolean[targetSum+1];
        dp[0]=true;
        for(int number:nums){
            for(int sum=targetSum;sum>=number;sum--){
                dp[sum]=dp[sum] || dp[sum-number];
            }
        }
        return dp[targetSum];
    }
}
