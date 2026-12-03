class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int minDiff=Integer.MAX_VALUE;
        int ans=Integer.MAX_VALUE;
        for (int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            int left=i+1;
            int right=nums.length-1;
            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                int diff=Math.abs(target-sum);
                if(diff<minDiff){
                    minDiff=diff;
                    ans=sum;
                }
                if(sum<target){
                    left++;
                }else if(sum>target){
                    right--;
                }else{
                    return sum;
                }

            }
        }
        return ans;
    }
}