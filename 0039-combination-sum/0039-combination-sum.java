class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        recurFunc(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    private void recurFunc(int ind, int[] candidates,int target, List<List<Integer>> ans, List<Integer> temp){
        if(ind == candidates.length){
            if(target == 0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        if(candidates[ind]<= target){
            temp.add(candidates[ind]);
            recurFunc(ind,candidates, target- candidates[ind], ans , temp);
            temp.remove(temp.size()-1);
        }

        recurFunc(ind+1, candidates, target, ans, temp);
    }
}