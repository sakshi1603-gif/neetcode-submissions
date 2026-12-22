
class Solution {

    List<List<Integer>> ans = new ArrayList<>();
    int t;

    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<Integer> temp = new ArrayList<>();
        t = target;

        solve(0, nums, 0, temp);

        return ans;
    }

    public void solve(int idx, int[] nums, int sum, List<Integer> temp) {

        // Base condition 1: Target reached, save the combination
        if (sum == t) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Base condition 2: No elements left or sum exceeds target
        if (idx == nums.length || sum > t) {
            return;
        }

        // Choice A: Include the current element
        temp.add(nums[idx]);
        sum = sum + nums[idx];

        // Explore: Same index because an element can be reused
        solve(idx, nums, sum, temp);

        // Backtrack: Remove the last added element
        int a = temp.remove(temp.size() - 1);
        sum = sum - a;

        // Choice B: Exclude the current element
        // Move to the next index
        solve(idx + 1, nums, sum, temp);
    }
}
