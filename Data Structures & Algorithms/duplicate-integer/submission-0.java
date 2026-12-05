class Solution {
    public boolean hasDuplicate(int[] nums) {
        // for (int i=0; i<nums.length; i++){
        //     for (int j=0; j<nums.length; j++){
        //         if(nums[i]==nums[j]){
        //             return True;
        //         }
        //     }
        // }
        // return False;

        Set<Integer> seen= new HashSet<>();
        for (int num: nums){
            if(seen.contains(num)){
                return true;
            }
            seen.add(num);
        }
        return false;
    }
}