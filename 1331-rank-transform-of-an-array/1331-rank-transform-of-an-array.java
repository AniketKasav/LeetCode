class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] temp=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            temp[i]=arr[i];
        }
        Arrays.sort(temp);
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(temp[i])){
                map.put(temp[i],map.size()+1);
            }
        }
        int[] ans=new int[arr.length];
        for(int j=0;j<arr.length;j++){
            ans[j]=map.get(arr[j]);
        }
        return ans;
    }
}