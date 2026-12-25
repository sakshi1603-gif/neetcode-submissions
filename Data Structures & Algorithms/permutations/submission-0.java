class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean[] visited;

    public List<List<Integer>> permute(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        visited = new boolean[nums.length];

        solve(nums, temp);

        return ans;
    }

    public void solve(int[] nums, List<Integer> temp) {

        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (!visited[i]) {

                // Choose
                temp.add(nums[i]);
                visited[i] = true;

                // Explore
                solve(nums, temp);

                // Backtrack
                temp.remove(temp.size() - 1);
                visited[i] = false;
            }
        }
    }
}