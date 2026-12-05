class Solution {
    Set<List<Integer>> set=new HashSet<>();
    List<List<Integer>> ls=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
       List<Integer> ans=new ArrayList<>();
        helpher(candidates,ans,target,0);
        return ls;
    }

    void helpher(int[] candidates,List<Integer> ans,int target,int idx){
        if(idx>=candidates.length)return ;
        if(target<0){
            return;
        }
        if(target==0){
            if(!set.contains(ans)){
                ls.add(new ArrayList<>(ans));
                set.add(new ArrayList<>(ans));
            }
            return;
        }
        ans.add(candidates[idx]);
        helpher(candidates,ans,target-candidates[idx],idx);
        ans.remove(ans.size()-1);
        helpher(candidates,ans,target,idx+1);
       

    }
}