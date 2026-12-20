class Solution {
    public String frequencySort(String s) {
         HashMap<Character,Integer> map=new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        ArrayList<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());

        Collections.sort(list,(a,b)-> {
            if(a.getValue().equals(b.getValue())){
                return Character.compare(a.getKey(),b.getKey());
            }
            return Integer.compare(b.getValue(),a.getValue());
        });

        StringBuilder sb=new StringBuilder();

        for(Map.Entry<Character,Integer> entry:list){

            for(int i=0;i<entry.getValue();i++){
                sb.append(entry.getKey());
            }    
        }
        return sb.toString();
        
    }
}