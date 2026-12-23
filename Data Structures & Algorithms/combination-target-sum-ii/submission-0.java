class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    int t;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        t = target;
        Arrays.sort(candidates);

        List<Integer> temp = new ArrayList<>();
        solve(0, candidates, 0, temp);

        return ans;
    }

    public void solve(int idx, int[] nums, int sum, List<Integer> temp) {

        if (sum == t) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (idx == nums.length || sum > t) {
            return;
        }

        // Include current element
        temp.add(nums[idx]);
        solve(idx + 1, nums, sum + nums[idx], temp);

        // Backtrack
        temp.remove(temp.size() - 1);

        // Exclude current element and skip duplicates
        int next = idx + 1;

        while (next < nums.length && nums[next] == nums[idx]) {
            next++;
        }

        solve(next, nums, sum, temp);
    }
}