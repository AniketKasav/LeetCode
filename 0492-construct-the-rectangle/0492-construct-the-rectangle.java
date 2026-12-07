class Solution {
    public int[] constructRectangle(int area) {
        // int[] ans=new int[2];
        // int mindiff=Integer.MAX_VALUE;
        // for(int i=1;i<=area;i++){
        //     if(area%i==0){
        //         int len=i;
        //         int width=area/i;
        //         if(len>=width){
        //             if(mindiff>(len-width)){
        //                 ans[0]=len;
        //                 ans[1]=width;
        //                 mindiff=len-width;
        //             }
        //         }
        //     }
        // }
        // return ans;

        int width=(int)Math.sqrt(area);

        while(area%width!=0){
            width--;
        }
        int len=area/width;
        return new int[]{len,width};
    }
}