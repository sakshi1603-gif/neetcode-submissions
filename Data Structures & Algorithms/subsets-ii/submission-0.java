class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<Integer> temp = new ArrayList<>();

        backtracking(0, nums, temp);

        return ans;
    }

    public void backtracking(int idx, int[] nums, List<Integer> temp) {

        ans.add(new ArrayList<>(temp));

        for (int i = idx; i < nums.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);

            // Explore
            backtracking(i + 1, nums, temp);

            // Backtrack
            temp.remove(temp.size() - 1);
        }
    }
}