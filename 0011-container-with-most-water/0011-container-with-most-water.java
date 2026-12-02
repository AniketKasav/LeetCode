class Solution {
    public int maxArea(int[] height) {
        int maxA=Integer.MIN_VALUE;
        int i=0;
        int j=height.length-1;

        while(i<j){
            int h=Math.min(height[i],height[j]);
            int w=j-i;
            maxA=Math.max(maxA,h*w);

            if(height[i]<height[j]){
                i++;
            }
            else if(height[i]>height[j]){
                j--;
            }else{
                i++;
            }

        }
        return maxA;
    }
}