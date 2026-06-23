class Solution {
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> ans = new ArrayList<>();
        find(nums, target, 0, ans);
        return list;
    }

    public void find(int[] nums, int target, int index, List<Integer> ans)
    {
        if(target == 0)
        {
            list.add(new ArrayList(ans));//how to initialize new list in list of list
            return;
        }

        if(target < 0 || index >= nums.length) return;

        ans.add(nums[index]);
        find(nums, target - nums[index], index, ans);
        ans.remove(ans.size() - 1); //we remove the last number
        find(nums, target, index + 1, ans);
    }
}
