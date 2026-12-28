class Solution {
    public int minDifference(int[] nums) {
        Arrays.sort(nums);
        int m=Integer.MAX_VALUE;
        int n=nums.length;
        if(n<=4)return 0;
        m=Math.min(m,nums[n-4]-nums[0]);
        m=Math.min(m,nums[n-3]-nums[1]);
        m=Math.min(m,nums[n-2]-nums[2]);
        m=Math.min(m,nums[n-1]-nums[3]);
        return m;
    }
}