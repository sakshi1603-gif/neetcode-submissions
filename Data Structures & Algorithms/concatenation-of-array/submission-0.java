class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length ;
        int [] ans = new int[n+n];
        int idx = 0;
        int anslen = n+n;
        for(int i = 0; i<anslen;i++){
            if(idx<n){
                ans[i]=nums[idx];
            }else{
                idx = 0;
                ans[i]=nums[idx];
            }
            idx++;
        }
        return ans;
    }
}