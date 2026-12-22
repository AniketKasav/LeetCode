class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int freq=0;
       int ele=nums[0];
       int n=nums.length;
       for(int i=0;i<n;i++){
        if(ele==nums[i]){
            freq++;
            if(freq>n/2){
                return ele;
            }
        }else{
            ele=nums[i];
            freq=1;
        }
       } 
       return 0;
    }
}