class Solution {
    public String intToRoman(int num) {
        int[] value=new int[]{
            1000,900,500,400,100,90,50,40,10,9,5,4,1
        };
        String[] chrs=new String[]{"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<value.length;i++){
            int val=value[i];
            while(num>=val){
                sb.append(chrs[i]);
                num-=val;
            }
        }
        return sb.toString();
    }
}