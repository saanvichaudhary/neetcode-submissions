class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> e= new HashMap<>();
        for (int i=0; i<nums.length; i++){
            int complement= target- nums[i];
            if(e.containsKey(complement) ){
                return new int[]{e.get(complement), i};
            }
            e.put(nums[i],i);
        }
        return new int[]{};
    }
}
