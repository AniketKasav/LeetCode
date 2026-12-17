class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n==1)return 0;
        // if(n==2)return Math.abs(nums[0]-nums[1]);
        int diff=0;
        int maxdiff=Integer.MIN_VALUE;

        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            diff=nums[i]-nums[i-1];
            if(diff>maxdiff){
                maxdiff=diff;
            }
        }
        return maxdiff;
    }
}