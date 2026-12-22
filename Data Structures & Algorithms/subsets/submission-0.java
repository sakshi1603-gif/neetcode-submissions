class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {

        List<Integer> temp = new ArrayList<>();

        solve(0, nums, temp);

        return ans;
    }

    public void solve(int index, int[] nums, List<Integer> temp) {

        // Base condition
        if (index==nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Choice 1: Include current element
        temp.add(nums[index]);

        solve(index+1 , nums , temp);

        // Backtracking: Remove the last added element
        temp.remove(temp.size() - 1);

        // Choice 2: Exclude current element
        solve(index+1 , nums,temp);
    }
}