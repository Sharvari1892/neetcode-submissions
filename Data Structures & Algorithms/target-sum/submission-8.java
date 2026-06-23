class Solution {
    int cnt;
    public int findTargetSumWays(int[] nums, int target) {
        cnt = 0;
        find(nums, target, 0, 0);
        return cnt;
    }

    public void find(int[] nums, int target, int sum, int i)
    {
        if(i == nums.length && sum == target)
        {
            cnt++;
            return;
        }

        if(i >= nums.length) return;

        find(nums, target, sum + nums[i], i + 1);
        find(nums, target, sum - nums[i], i + 1);
        return;
    }
}
