class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int contains;

        for(int i=0;i<nums.length;i++){
            contains = target - nums[i];

            if(hm.containsKey(contains)){
                return new int[]{hm.get(contains),i};
            }
            hm.put(nums[i],i);
        } 
        return new int[]{-1,-1};
    }
}
