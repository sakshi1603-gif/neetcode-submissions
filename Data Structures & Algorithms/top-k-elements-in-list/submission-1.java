class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num , map.getOrDefault(num , 0)+1);
        }
        HashMap<Integer , List<Integer>> map2 = new HashMap<>();
        for(int key : map.keySet()){
            int bucket = map.get(key);
            if(!map2.containsKey(bucket)){
                map2.put(bucket , new ArrayList<>());
            }
            map2.get(bucket).add(key);
        }
        int [] ans = new int[k];
        int idx = 0;
        for(int freq = nums.length ; freq>=0;freq--){
            if(map2.containsKey(freq)){
                for(int num : map2.get(freq)){
                    ans[idx++] = num;
                    if(idx == k){
                        return ans ;
                    }
                }
            }
        }
        return ans;
    }
}
