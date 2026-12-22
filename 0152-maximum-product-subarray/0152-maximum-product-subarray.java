class Solution {
    public int maxProduct(int[] nums) {
        int currMaxPrdt=nums[0];
        int currMinPrdt=nums[0];
        int maxPrdt=nums[0];
        for(int i=1;i<nums.length;i++){
            int temp=currMaxPrdt;
            currMaxPrdt=Math.max(nums[i],Math.max(currMaxPrdt*nums[i],currMinPrdt*nums[i]));
            currMinPrdt=Math.min(nums[i],Math.min(temp*nums[i],currMinPrdt*nums[i]));
            maxPrdt=Math.max(maxPrdt,currMaxPrdt);
        }
        return maxPrdt;
        
    }
}