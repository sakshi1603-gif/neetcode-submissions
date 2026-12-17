class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        for(int i =0 ; i<nums.length;i++){
            int sp = nums[i];
            if(!set.contains(sp-1)){
                int len = 1 ;
                while(set.contains(sp+1)){
                    len++;
                    sp = sp+1;
                }
               ans = Math.max(ans , len);
            }

        }
        return ans;

    }
}
