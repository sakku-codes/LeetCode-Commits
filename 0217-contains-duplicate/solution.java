class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            if(set.contains(n))
                return true; //duplicate
                set.add(n);
            
        } 
        return false;
    }
}
