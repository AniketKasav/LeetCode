class Solution {
    public String removeDigit(String number, char digit) {
        String max="";
        StringBuilder sb=new StringBuilder(number);

        for(int i=0;i<number.length();i++){
            if(number.charAt(i)==digit){
                sb.deleteCharAt(i);
                String temp=sb.toString();
                if(temp.compareTo(max)>0){
                    max=temp;
                }
                sb.insert(i,number.charAt(i));
            }
        }

        return max;
    }
}