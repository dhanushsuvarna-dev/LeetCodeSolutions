class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> subs = new ArrayList<>();
        dfs(nums, 0, subs, new ArrayList<>());
        return subs;
    }

private void dfs(int[] nums,int idx,  List<List<Integer>> subs,List<Integer> sub){
    if(idx >= nums.length){
        subs.add(new ArrayList<>(sub));
        return;
    }
    sub.add(nums[idx]);
    dfs(nums, idx+1, subs, sub);

    sub.remove(sub.size()-1);
    dfs(nums, idx+1, subs, sub);
}
}