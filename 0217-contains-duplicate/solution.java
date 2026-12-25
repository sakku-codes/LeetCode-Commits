class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(set.size() == 0){
                set.add(nums[i]);
            }

            else{
                if(set.contains(nums[i])){
                    return true;
                }
                set.add(nums[i]);
            }
        }
        return false;
    }
}
